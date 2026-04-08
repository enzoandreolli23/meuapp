package com.example.meuapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private Button btnMostrar, btnApagar;
        private TextView txtInformação;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Referência dos componentes
        btnMostrar = findViewById(R.id.btnMostrar);
        btnApagar = findViewById(R.id.btnApagar);
        txtInformação = findViewById(R.id.txtInformacao);

        // Botão Mostrar
        btnMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { txtInformação.setVisibility(View.VISIBLE);

            }
        });

        // Botão Apagar
         btnApagar.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {

            txtInformação.setVisibility(View.GONE);
        }
         });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}