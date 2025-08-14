package com.example.myapplication;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etNumero;
    private Button btnCalcular;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumero = findViewById(R.id.etNumero);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        btnCalcular.setOnClickListener(v -> {
            String entrada = etNumero.getText().toString().trim();

            // 1) Vacío
            if (entrada.isEmpty()) {
                Toast.makeText(this, "El campo está vacío.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2) Permitir coma decimal (la cambiamos por punto)
            String normalizada = entrada.replace(',', '.');

            double numero;
            try {
                numero = Double.parseDouble(normalizada);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Debes ingresar un número válido.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 3) Negativos
            if (numero < 0) {
                Toast.makeText(this, "No se puede calcular la raíz de un número negativo.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 4) Calcular y mostrar con 2 decimales
            double resultado = Math.sqrt(numero);
            tvResultado.setText(String.format(Locale.US, "Resultado: %.2f", resultado));
        });
    }
}
