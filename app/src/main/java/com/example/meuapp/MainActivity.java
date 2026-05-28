package com.example.meuapp;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import kotlin.Suppress;

public class MainActivity extends AppCompatActivity {

    SQLiteDatabase sqLiteDatabase;
    ImageButton buttonSalvar;
    EditText editText;
    ArrayAdapter<String> adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        //Inicializar o banco de dados ou abrir caso o mesmo não exista
        sqLiteDatabase = openOrCreateDatabase("notas", MODE_PRIVATE, null);

        sqLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS notas (id INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT, nota TEXT)");

        /*String titulo="joão";
        sqLiteDatabase.execSQL("INSERT INTO notas VALUES (1,' "+titulo+"', '')");*/

        /* nomeColuna, valor*/
//        ContentValues contentValues = new ContentValues();
//        contentValues.put("titulo", "João");
//        contentValues.put("nota", "77777777");

        editText = findViewById(R.id.editText);
        buttonSalvar = findViewById(R.id.imageButton);

        buttonSalvar.setOnClickListener(e-> {
            ContentValues contentValues = new ContentValues();
            contentValues.put("titulo", editText.getText().toString());
            contentValues.put("nota", editText.getText().toString());
            sqLiteDatabase.insert("notas", null, contentValues);
            listagem();

        });

        listagem();

    }

    public void listagem(){

        Cursor c = sqLiteDatabase.rawQuery("SELECT id, id*10, titulo, nota FROM notas", null);
        // Cursor c= sqLiteDatabase.rawQuery("SELECT * FROM notas", null);
        c.moveToFirst(); //movimenta o ponteiro do cursor para o primeiro registro recuperado

        ArrayList<Nota> listaNotas = new ArrayList<>();

        while (!c.isAfterLast()) {

            @SuppressLint("Range") int id = c.getInt(c.getColumnIndex("id"));
            @SuppressLint("Range") String titulo = c.getString(c.getColumnIndex("titulo"));
            @SuppressLint("Range") String nota = c.getString(c.getColumnIndex("nota"));

            Nota n = new Nota(id,titulo,nota);
            listaNotas.add(n);
            Log.d("SELECT", Integer.toString(id) + "," + titulo + ", " + nota);

            c.moveToNext();

        }

        ListView lv=findViewById(R.id.listview);
        ArrayList<String> listaTitulos = new ArrayList<>();
        for(Nota nota : listaNotas){
            listaTitulos.add(nota.titulo);
        }
        adapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,android.R.id.text1,listaTitulos);
        lv.setAdapter(adapter);

    }

}