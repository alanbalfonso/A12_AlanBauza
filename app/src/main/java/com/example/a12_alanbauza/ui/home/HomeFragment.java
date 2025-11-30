package com.example.a12_alanbauza.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.example.a12_alanbauza.DB.GestorBD;
import com.example.a12_alanbauza.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class HomeFragment extends Fragment {

    // Vistas
    private TextInputEditText etTitulo, etDirector, etAnio, etGenero, etResena;
    private RatingBar rbCalificacion;
    private Button btnAgregar, btnEditar, btnEliminar;
    private ListView listaPeliculas;

    // Lógica y Datos
    private GestorBD gestor;
    private ArrayAdapter<String> adaptador;
    private ArrayList<String> listaDatos;
    private int idSeleccionado = -1;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_home, container, false);

        // Inicializar vistas
        etTitulo = root.findViewById(R.id.etTitulo);
        etDirector = root.findViewById(R.id.etDirector);
        etAnio = root.findViewById(R.id.etAnio);
        etGenero = root.findViewById(R.id.etGenero);
        etResena = root.findViewById(R.id.etResena);
        rbCalificacion = root.findViewById(R.id.rbCalificacion);
        btnAgregar = root.findViewById(R.id.btnAgregar);
        btnEditar = root.findViewById(R.id.btnEditar);
        btnEliminar = root.findViewById(R.id.btnEliminar);
        listaPeliculas = root.findViewById(R.id.listaPeliculas);

        // Inicializar base de datos
        gestor = new GestorBD(getContext());

        // Cargar datos iniciales
        actualizarLista();

        // Configurar listeners
        configurarListeners();

        return root;
    }

    private void configurarListeners() {
        // BOTÓN AGREGAR
        btnAgregar.setOnClickListener(v -> agregarPelicula());

        // CLIC EN LA LISTA
        listaPeliculas.setOnItemClickListener((parent, view, position, id) -> {
            String textoFila = listaDatos.get(position);
            String primeraLinea = textoFila.split("\n")[0];
            String[] partes = primeraLinea.split(" - ");

            idSeleccionado = Integer.parseInt(partes[0]);
            cargarPeliculaSeleccionada(idSeleccionado);

            btnAgregar.setEnabled(false);
            btnEditar.setEnabled(true);
            btnEliminar.setEnabled(true);
        });

        // BOTÓN EDITAR
        btnEditar.setOnClickListener(v -> editarPelicula());

        // BOTÓN ELIMINAR
        btnEliminar.setOnClickListener(v -> eliminarPelicula());
    }

    private void agregarPelicula() {
        String titulo = etTitulo.getText().toString().trim();
        float calificacion = rbCalificacion.getRating();

        if (titulo.isEmpty() || calificacion == 0) {
            Toast.makeText(getContext(), "El título y la calificación son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        String director = etDirector.getText().toString().trim();
        int anio = etAnio.getText().toString().isEmpty() ? 0 :
                Integer.parseInt(etAnio.getText().toString());
        String genero = etGenero.getText().toString().trim();
        String resena = etResena.getText().toString().trim();
        String fechaVista = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());

        gestor.insertarPelicula(titulo, director, anio, genero, calificacion, resena, fechaVista);
        reiniciarFormulario();
        Toast.makeText(getContext(), "Película agregada", Toast.LENGTH_SHORT).show();
    }

    private void cargarPeliculaSeleccionada(int id) {
        GestorBD.Pelicula pelicula = gestor.obtenerPelicula(id);

        if (pelicula != null) {
            etTitulo.setText(pelicula.titulo);
            etDirector.setText(pelicula.director);
            etAnio.setText(pelicula.anio > 0 ? String.valueOf(pelicula.anio) : "");
            etGenero.setText(pelicula.genero);
            rbCalificacion.setRating(pelicula.calificacion);
            etResena.setText(pelicula.resena);
        }
    }

    private void editarPelicula() {
        if (idSeleccionado == -1) return;

        String titulo = etTitulo.getText().toString().trim();

        if (titulo.isEmpty()) {
            Toast.makeText(getContext(), "El título es obligatorio", Toast.LENGTH_SHORT).show();
            return;
        }

        String director = etDirector.getText().toString().trim();
        int anio = etAnio.getText().toString().isEmpty() ? 0 :
                Integer.parseInt(etAnio.getText().toString());
        String genero = etGenero.getText().toString().trim();
        float calificacion = rbCalificacion.getRating();
        String resena = etResena.getText().toString().trim();
        String fechaVista = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());

        gestor.editarPelicula(idSeleccionado, titulo, director, anio, genero,
                calificacion, resena, fechaVista);
        reiniciarFormulario();
        Toast.makeText(getContext(), "Película editada", Toast.LENGTH_SHORT).show();
    }

    private void eliminarPelicula() {
        if (idSeleccionado != -1) {
            gestor.eliminarPelicula(idSeleccionado);
            reiniciarFormulario();
            Toast.makeText(getContext(), "Película eliminada", Toast.LENGTH_SHORT).show();
        }
    }

    private void actualizarLista() {
        listaDatos = gestor.consultarPeliculasParaLista();
        adaptador = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_2,
                android.R.id.text1, listaDatos);
        listaPeliculas.setAdapter(adaptador);
    }

    private void reiniciarFormulario() {
        etTitulo.setText("");
        etDirector.setText("");
        etAnio.setText("");
        etGenero.setText("");
        etResena.setText("");
        rbCalificacion.setRating(0);
        idSeleccionado = -1;
        btnAgregar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
        actualizarLista();
    }

    @Override
    public void onResume() {
        super.onResume();
        actualizarLista();
    }
}