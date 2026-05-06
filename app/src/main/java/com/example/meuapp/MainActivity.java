package com.example.meuapp;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView lv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        lv=findViewById(R.id.listview);

        //Recuperar dados datasource

        PlanetaController pcontroller =new PlanetaController();

        AdapterPlaneta adaptador = new AdapterPlaneta(
                this,
                //xml,
                pcontroller.listaPlanetas();
        )

        lv.setAdapter(adaptador);


    }
}