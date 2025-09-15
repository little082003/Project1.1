package com.example.project.Main;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.project.Class.UserEntity;
import com.example.project.database.AppDatabase;
import com.example.project.R;

public class MainActivity extends AppCompatActivity {

    EditText inputEmail, inputPassword;
    Button btnLogin, btnGoSignup;
    AppDatabase db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Database instance
        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "note_database")
                .allowMainThreadQueries()
                .build();
        db = AppDatabase.getInstance(getApplicationContext());

        // Binding views
        inputEmail = findViewById(R.id.inputEmail);
        inputPassword = findViewById(R.id.inputPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnGoSignup = findViewById(R.id.btnGoSignup);

        // Login button
        btnLogin.setOnClickListener(v -> {
            String email = inputEmail.getText().toString();
            String password = inputPassword.getText().toString();

            UserEntity user = db.userDao().login(email, password);
            if (user != null) {
                Toast.makeText(this, "Welcome " + user.username, Toast.LENGTH_SHORT).show();
                Toast.makeText(this, getString(R.string.login_welcome, user.username), Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, MainScreen.class);
                intent.putExtra("username", user.username); // ส่งชื่อไป Dashboard
                intent.putExtra("email", user.email);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                Toast.makeText(this, R.string.login_invalid, Toast.LENGTH_SHORT).show();
            }
        });

        // Go to signup
        btnGoSignup.setOnClickListener(v -> startActivity(new Intent(this, Signup.class)));
    }
}
