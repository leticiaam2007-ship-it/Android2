package com.example.meuapp;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    SQLiteDatabase sqLiteDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        sqLiteDatabase = openOrCreateDatabase("Notas", MODE_PRIVATE, null);

        sqLiteDatabase.execSQL("CREATE TABLE notas (id INTEGER PRIMARY KEY AUTOINCREMENT,titulo TEXT,nota TEXT)");


        ContentValues contentValues = new ContentValues();
        contentValues.put("titulo", "João");
        contentValues.put("nota", "77");

        sqLiteDatabase.insert("0000notas", null, contentValues);
        ListView lv =findViewById(R.id.listview);

        //para recuperar dados

        Cursor c = sqLiteDatabase.rawQuery("SELECT id,id*10,titulo,nota FROM notas", null);
        c.moveToFirst();//movimenta o curso para o primeiro refgistro realizado
        ArrayList<Nota> listaNotas= new ArrayList<>();

        while (c.isAfterLast()) {

            int id = c.getInt(c.getColumnIndex("id"));
            String titulo = c.getString(c.getColumnIndex("titulo"));
            String nota = c.getString(c.getColumnIndex("titulo"));
            Nota n = new Nota(id,titulo,nota);
            listaNotas.add(n);
            Log.d("SELECT", Integer.toString(id) + "," + nota);
            c.moveToNext();
        }
        ArrayList<String> listatitulos =new ArrayList<>();
        for (Nota nota:listaNotas){
            listatitulos.add(nota.titulo);
        }
    }
}