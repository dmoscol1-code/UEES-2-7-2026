package com.example.ejemplo;

import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import java.util.ArrayList;

public class DynamicTable {
    private TableLayout table;
    private Context contexto;
    private String[] cabecera;
    private ArrayList<String[]> datos;
    private TableRow fila;
    private TextView celda;

    public DynamicTable(TableLayout table, Context contexto) {
        this.table = table;
        this.contexto = contexto;
    }

    public void setCabecera(String[] cabecera) {
        this.cabecera = cabecera;
    }

    public void setDatos(ArrayList<String[]> datos) {
        this.datos = datos;
    }

    private void nuevaFila() {
        fila = new TableRow(contexto);
    }

    private void nuevaCelda() {
        celda = new TextView(contexto);
        celda.setGravity(Gravity.CENTER);
        celda.setTextSize(14);
    }

    public void crearCabecera() {
        nuevaFila();
        for (String titulo : cabecera) {
            nuevaCelda();
            celda.setText(titulo);
            celda.setTextSize(24);
            celda.setBackgroundColor(Color.LTGRAY);
            fila.addView(celda, parametrosCelda());
        }
        table.addView(fila);
    }

    public void crearFilas() {
        for (String[] datosfila : datos) {
            nuevaFila();
            for (String dato : datosfila) {
                nuevaCelda();
                celda.setText(dato);
                celda.setTextSize(18);
                fila.addView(celda, parametrosCelda());
            }
            table.addView(fila);
        }
    }

    private TableRow.LayoutParams parametrosCelda() {
        TableRow.LayoutParams parametros = new TableRow.LayoutParams();
        parametros.setMargins(1, 1, 1, 1);
        parametros.weight = 1;
        return parametros;
    }
}