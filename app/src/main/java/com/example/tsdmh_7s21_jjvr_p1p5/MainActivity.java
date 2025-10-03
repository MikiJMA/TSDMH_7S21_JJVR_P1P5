package com.example.tsdmh_7s21_jjvr_p1p5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.math.BigInteger;

public class MainActivity extends AppCompatActivity {

    EditText txtnum1, txtnum2;
    Button btnp1sumar, btnp1resta, btnp1divi, btnp1multi, btnp1potencia, btnp1potenciaN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtnum1 = findViewById(R.id.txtnum1);
        txtnum2 = findViewById(R.id.txtnum2);

        btnp1sumar = findViewById(R.id.btnp1sumar);
        btnp1resta = findViewById(R.id.btnp1resta);
        btnp1divi = findViewById(R.id.btnp1divi);
        btnp1multi = findViewById(R.id.btnp1multi);
        btnp1potencia = findViewById(R.id.btnp1potencia);
        btnp1potenciaN = findViewById(R.id.btnp1potenciaN);
    }

    public void oneclicksumar(View v) {
        try {
            int num1 = Integer.parseInt(txtnum1.getText().toString());
            int num2 = Integer.parseInt(txtnum2.getText().toString());
            abrirResultado("El resultado de la suma es: " + (num1 + num2));
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Formato no válido o campos vacíos", Toast.LENGTH_SHORT).show();
        }
    }

    public void oneclickrestar(View v) {
        try {
            int num1 = Integer.parseInt(txtnum1.getText().toString());
            int num2 = Integer.parseInt(txtnum2.getText().toString());
            abrirResultado("El resultado de la resta es: " + (num1 - num2));
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Formato no válido o campos vacíos", Toast.LENGTH_SHORT).show();
        }
    }

    public void oneclickmultiplicar(View v) {
        try {
            BigInteger n1 = new BigInteger(txtnum1.getText().toString().trim());
            BigInteger n2 = new BigInteger(txtnum2.getText().toString().trim());
            BigInteger res = n1.multiply(n2);
            abrirResultado("Multiplicación: " + res.toString());
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Formato no válido", Toast.LENGTH_SHORT).show();
        }
    }

    public void oneclickdividir(View v) {
        try {
            int num1 = Integer.parseInt(txtnum1.getText().toString());
            int num2 = Integer.parseInt(txtnum2.getText().toString());
            if (num2 != 0) {
                abrirResultado("El resultado de la división es: " + ((double) num1 / num2));
            } else {
                Toast.makeText(this, "No se puede dividir por cero", Toast.LENGTH_LONG).show();
            }
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Formato no válido o campos vacíos", Toast.LENGTH_SHORT).show();
        }
    }

    public void oneclickpotencia(View v) {
        String s1 = txtnum1.getText().toString().trim();
        if (s1.isEmpty()) {
            Toast.makeText(this, "Debes capturar un número", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            BigInteger n1 = new BigInteger(s1);
            BigInteger res = n1.pow(2);
            abrirResultado("Al cuadrado: " + res.toString());
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Formato no válido", Toast.LENGTH_SHORT).show();
        }
    }

    public void oneclickpotenciaN(View v) {
        String s1 = txtnum1.getText().toString().trim();
        String s2 = txtnum2.getText().toString().trim();
        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Debes capturar base y exponente", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            BigInteger base = new BigInteger(s1);
            int exp = Integer.parseInt(s2);
            if (exp < 0) {
                Toast.makeText(this, "Exponente debe ser ≥ 0", Toast.LENGTH_SHORT).show();
                return;
            }
            BigInteger res = base.pow(exp);
            abrirResultado("Potencia: " + res.toString());
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Formato no válido", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirResultado(String resultado) {
        Intent intent = new Intent(this, ResultadoActivity2.class);
        intent.putExtra("resultado", resultado);
        startActivity(intent);
    }
}
