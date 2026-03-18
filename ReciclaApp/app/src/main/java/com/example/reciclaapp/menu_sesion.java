package com.example.reciclaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class menu_sesion extends AppCompatActivity {
 // editext
    EditText correo;
    EditText contraseña;
    Button btn_login;
    TextView btnRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_sesion);

        // Botón para iniciar sesión e ir al menú principal
        correo = findViewById(R.id.txtCorreo);
        contraseña = findViewById(R.id.txtPassword);
        btn_login = findViewById(R.id.btnLogin);
        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String correotexto = correo.getText().toString().trim();
                String password = contraseña.getText().toString().trim();

                // Validación
                if(correotexto.isEmpty() || password.isEmpty()){
                    Toast.makeText(menu_sesion.this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Credenciales de prueba (puedes cambiarlas)
                if(correotexto.equals("admin@gmail.com") && password.equals("1234")){
                    Intent irinicio = new Intent(menu_sesion.this, menu_principal.class);
                    startActivity(irinicio);
                    finish();
                } else {
                    Toast.makeText(menu_sesion.this, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // TextView que actúa como botón para ir a la pantalla de registro
        btnRegistro = findViewById(R.id.btnRegistro);
        btnRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irregistro = new Intent(menu_sesion.this, menu_registrase.class);
                startActivity(irregistro);
            }
        });

    }
}
