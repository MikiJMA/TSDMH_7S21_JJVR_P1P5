package com.example.tsdmh_7s21_jjvr_p1p5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultadoActivity2 extends AppCompatActivity {

    TextView lblResultado;
    Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resulatado2);

        lblResultado = findViewById(R.id.lblResultado);
        btnRegresar = findViewById(R.id.btnRegresar);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("resultado")) {
            String resultado = intent.getStringExtra("resultado");
            lblResultado.setText(resultado);
        }

        btnRegresar.setOnClickListener(v -> {
            finish(); // regresa al MainActivity
        });
    }
}
