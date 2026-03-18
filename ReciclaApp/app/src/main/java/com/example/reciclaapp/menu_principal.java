package com.example.reciclaapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class menu_principal extends AppCompatActivity {

    ImageView img_bombilla;
    ImageView img_localizar;
    ImageView img_usuario;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_principal);

        img_bombilla = findViewById(R.id.img_bombilla);
        img_bombilla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iridea = new Intent(menu_principal.this, menu_ideas.class);
                startActivity(iridea);
            }
        });
        img_localizar = findViewById(R.id.img_localizado);
        img_localizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irlocalizar = new Intent(menu_principal.this, menu_ubcacion.class);
                startActivity(irlocalizar);
            }
        });
        img_usuario = findViewById(R.id.img_usuario);
        img_usuario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irperfil = new Intent(menu_principal.this, menu_perfil.class);
                startActivity(irperfil);
            }
        });


    }
}