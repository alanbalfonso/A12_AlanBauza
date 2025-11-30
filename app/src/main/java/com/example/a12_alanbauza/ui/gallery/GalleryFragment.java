package com.example.a12_alanbauza.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.a12_alanbauza.DB.GestorBD;
import com.example.a12_alanbauza.PeliculaDetalladaAdapter;
import com.example.a12_alanbauza.R;
import java.util.ArrayList;

public class GalleryFragment extends Fragment {

    private ListView listaPeliculasDetallada;
    private TextView tvMensajeVacio;
    private GestorBD gestor;
    private PeliculaDetalladaAdapter adaptador;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_gallery, container, false);

        // Inicializar vistas
        listaPeliculasDetallada = root.findViewById(R.id.listaPeliculasDetallada);
        tvMensajeVacio = root.findViewById(R.id.tvMensajeVacio);

        // Inicializar gestor de base de datos
        gestor = new GestorBD(getContext());

        // Cargar películas
        cargarPeliculas();

        return root;
    }

    private void cargarPeliculas() {
        ArrayList<GestorBD.Pelicula> peliculas = gestor.obtenerTodasLasPeliculas();

        if (peliculas.isEmpty()) {
            listaPeliculasDetallada.setVisibility(View.GONE);
            tvMensajeVacio.setVisibility(View.VISIBLE);
        } else {
            listaPeliculasDetallada.setVisibility(View.VISIBLE);
            tvMensajeVacio.setVisibility(View.GONE);
            adaptador = new PeliculaDetalladaAdapter(getContext(), peliculas);
            listaPeliculasDetallada.setAdapter(adaptador);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // Recargar las películas cuando se regresa a este fragmento
        cargarPeliculas();
    }
}
