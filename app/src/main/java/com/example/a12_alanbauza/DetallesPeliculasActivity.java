package com.example.a12_alanbauza;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.a12_alanbauza.DB.GestorBD;
import java.util.ArrayList;

public class DetallesPeliculasActivity extends AppCompatActivity {

    private ListView listaPeliculasDetallada;
    private TextView tvMensajeVacio;
    private GestorBD gestor;
    private PeliculaDetalladaAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalles_peliculas);

        // Configurar Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // Inicializar vistas
        listaPeliculasDetallada = findViewById(R.id.listaPeliculasDetallada);
        tvMensajeVacio = findViewById(R.id.tvMensajeVacio);

        // Inicializar gestor de base de datos
        gestor = new GestorBD(this);

        // Cargar películas
        cargarPeliculas();
    }

    private void cargarPeliculas() {
        ArrayList<GestorBD.Pelicula> peliculas = gestor.obtenerTodasLasPeliculas();

        if (peliculas.isEmpty()) {
            listaPeliculasDetallada.setVisibility(View.GONE);
            tvMensajeVacio.setVisibility(View.VISIBLE);
        } else {
            listaPeliculasDetallada.setVisibility(View.VISIBLE);
            tvMensajeVacio.setVisibility(View.GONE);
            adaptador = new PeliculaDetalladaAdapter(this, peliculas);
            listaPeliculasDetallada.setAdapter(adaptador);
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Manejar el botón de regreso
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar las películas cuando se regresa a esta actividad
        cargarPeliculas();
    }
}
