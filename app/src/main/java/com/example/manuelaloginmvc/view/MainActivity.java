package com.example.manuelaloginmvc.view;

import com.example.manuelaloginmvc.controller.UsuarioController;
import com.example.manuelaloginmvc.model.Usuario;
import com.example.manuelaloginmvc.R;
import android.content.Context;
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

public class MainActivity extends AppCompatActivity {

    UsuarioController controller;
    Usuario usuario;
    EditText userName, password, email;
    Button signIn;

    Context context;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initComponents();

        signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean camposValidados = validaCampos();
                if (camposValidados){

                    usuario = new Usuario();
                    controller = new UsuarioController(getApplicationContext());

                    Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                    startActivity(intent);

                    String user = usuario.getEmail().toString();
                    String pass = usuario.getSenha().toString();

                    usuario.setEmail(user);
                    usuario.setSenha(pass);

                    boolean isCheckUser = controller.usuarioeSenha(user, pass);

                    if (!isCheckUser){

                        Toast.makeText(MainActivity.this, "Usuario Ainda Não Cadastrado", Toast.LENGTH_SHORT).show();

                    }else{

                        Intent home = new Intent(MainActivity.this, HomeActivity.class);
                        startActivity(home);

                    }

                }else{
                    Toast.makeText(context, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                }
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private boolean validaCampos() {
        boolean camposValidados = true;
        if( email.getText().toString().isEmpty() || password.getText().toString().isEmpty()){
           return false;
        };
        return true;
    }

    private void initComponents() {

        email = findViewById(R.id.edt_email);
        password = findViewById(R.id.edt_senha);
        signIn   = findViewById(R.id.btn_logar);
    }
}