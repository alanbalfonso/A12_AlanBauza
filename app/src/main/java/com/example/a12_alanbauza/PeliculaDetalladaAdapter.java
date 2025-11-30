package com.example.a12_alanbauza;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RatingBar;
import android.widget.TextView;
import com.example.a12_alanbauza.DB.GestorBD;
import java.util.ArrayList;

public class PeliculaDetalladaAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<GestorBD.Pelicula> peliculas;

    public PeliculaDetalladaAdapter(Context context, ArrayList<GestorBD.Pelicula> peliculas) {
        this.context = context;
        this.peliculas = peliculas;
    }

    @Override
    public int getCount() {
        return peliculas.size();
    }

    @Override
    public Object getItem(int position) {
        return peliculas.get(position);
    }

    @Override
    public long getItemId(int position) {
        return peliculas.get(position).id;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(
                    R.layout.item_pelicula_detallada, parent, false);
        }

        // Obtener la película actual
        GestorBD.Pelicula pelicula = peliculas.get(position);

        // Vincular vistas
        TextView tvTitulo = convertView.findViewById(R.id.tvTituloDetalle);
        TextView tvDirector = convertView.findViewById(R.id.tvDirectorDetalle);
        TextView tvAnio = convertView.findViewById(R.id.tvAnioDetalle);
        TextView tvGenero = convertView.findViewById(R.id.tvGeneroDetalle);
        RatingBar rbCalificacion = convertView.findViewById(R.id.rbCalificacionDetalle);
        TextView tvCalificacionNumero = convertView.findViewById(R.id.tvCalificacionNumero);
        TextView tvResena = convertView.findViewById(R.id.tvResenaDetalle);
        TextView tvFecha = convertView.findViewById(R.id.tvFechaDetalle);

        // Asignar valores
        tvTitulo.setText(pelicula.titulo);
        tvDirector.setText(pelicula.director != null && !pelicula.director.isEmpty()
                ? pelicula.director : "No especificado");
        tvAnio.setText(pelicula.anio > 0 ? String.valueOf(pelicula.anio) : "N/A");
        tvGenero.setText(pelicula.genero != null && !pelicula.genero.isEmpty()
                ? pelicula.genero : "No especificado");
        rbCalificacion.setRating(pelicula.calificacion);
        tvCalificacionNumero.setText(pelicula.calificacion + "/5");
        tvResena.setText(pelicula.resena != null && !pelicula.resena.isEmpty()
                ? pelicula.resena : "Sin reseña");
        tvFecha.setText("Fecha vista: " + pelicula.fechaVista);

        return convertView;
    }
}
