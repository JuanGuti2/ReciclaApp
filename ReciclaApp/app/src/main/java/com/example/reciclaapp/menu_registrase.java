package com.example.reciclaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class menu_registrase extends AppCompatActivity {
    TextView btnIrLogin;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_registrase);

        // TextView que actúa como botón para ir a la pantalla de Login
        btnIrLogin = findViewById(R.id.btnIrLogin);
        btnIrLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irLogin = new Intent(menu_registrase.this, menu_sesion.class);
                startActivity(irLogin);
            }
        });

        // Botón para registrarse e ir a la sesión (o menú principal)
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Aquí podrías guardar los datos y luego ir a login o principal
                Intent irSesion = new Intent(menu_registrase.this, menu_sesion.class);
                startActivity(irSesion);
            }
        });
    }
}
