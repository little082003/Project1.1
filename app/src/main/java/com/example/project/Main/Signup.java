package com.example.project.Main;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.project.Class.UserEntity;
import com.example.project.database.AppDatabase;
import com.example.project.R;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;
import com.example.project.database.AppDatabase;

public class Signup extends AppCompatActivity {

    EditText inputUsername, inputEmail, inputPassword;
    Button btnSignup;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Database instance
        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "note_database")
                .allowMainThreadQueries()
                .build();
        db = AppDatabase.getInstance(getApplicationContext());

        // Binding views
        inputUsername = findViewById(R.id.inputUsername);
        inputEmail = findViewById(R.id.inputEmail);
        inputPassword = findViewById(R.id.inputPassword);
        btnSignup = findViewById(R.id.btnSignup);

        // Signup button
        btnSignup.setOnClickListener(v -> {
            String username = inputUsername.getText().toString();
            String email = inputEmail.getText().toString();
            String password = inputPassword.getText().toString();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, R.string.signup_fill_all_fields, Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.userDao().findByEmail(email) == null) {
                UserEntity newUser = new UserEntity();
                newUser.username = username;
                newUser.email = email;
                newUser.password = password;

                db.userDao().insert(newUser);
                Toast.makeText(this, "Sign up successful! Please login.", Toast.LENGTH_SHORT).show();
                Toast.makeText(this, R.string.signup_success, Toast.LENGTH_SHORT).show();
                finish(); // กลับไป Login
            } else {
                Toast.makeText(this, "Email already exists!", Toast.LENGTH_SHORT).show();
                Toast.makeText(this, R.string.signup_email_exists, Toast.LENGTH_SHORT).show();
            }
        });
    }
}