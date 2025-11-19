package com.example.trilhas;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnConfig).setOnClickListener(v ->
                startActivity(new Intent(this, ConfigActivity.class)));

        findViewById(R.id.btnRegistrar).setOnClickListener(v ->
                startActivity(new Intent(this, RegistrarTrilhaActivity.class)));

        findViewById(R.id.btnConsultar).setOnClickListener(v ->
                startActivity(new Intent(this, ConsultarTrilhasActivity.class)));

        findViewById(R.id.btnCreditos).setOnClickListener(v ->
                startActivity(new Intent(this, CreditosActivity.class)));
    }
}
