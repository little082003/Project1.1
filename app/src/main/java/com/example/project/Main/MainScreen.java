package com.example.project.Main;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project.Class.UserAdapter;
import com.example.project.Class.UserEntity;
import com.example.project.R;
import com.example.project.database.AppDatabase;

import java.util.List;

public class MainScreen extends AppCompatActivity {

    private AppDatabase db;
    private UserAdapter adapter;
    private TextView txtWelcome;
    private TextView txtEmptyState;
    private TextView txtInstructions;
    private RecyclerView recyclerUsers;
    private Button btnLogout;
    @Nullable
    private String loggedInEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_screen);

        //txtWelcome = findViewById(R.id.txtWelcome);
//        btnLogout = findViewById(R.id.btnLogout);
        db = AppDatabase.getInstance(getApplicationContext());

        txtWelcome = findViewById(R.id.txtWelcome);
        txtEmptyState = findViewById(R.id.txtEmptyState);
        txtInstructions = findViewById(R.id.txtInstructions);
        recyclerUsers = findViewById(R.id.recyclerUsers);
        btnLogout = findViewById(R.id.btnLogout);

        adapter = new UserAdapter();
        recyclerUsers.setLayoutManager(new LinearLayoutManager(this));
        recyclerUsers.setAdapter(adapter);

        // รับค่า username จาก LoginActivity
        String username = getIntent().getStringExtra("username");
        //if (username != null) {
        // txtWelcome.setText("Welcome, " + username + "!");
        //}
        loggedInEmail = getIntent().getStringExtra("email");
        adapter.setLoggedInEmail(loggedInEmail);

        // ปุ่ม Logout → กลับไปหน้า Login
        /*btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        if (username != null && !username.isEmpty()) {
            txtWelcome.setText(getString(R.string.welcome_user, username));
        } else {
            txtWelcome.setText(R.string.welcome_default);
        }

        adapter.setOnUserLongClickListener(this::handleUserLongPress);

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });*/


        loadUsers();
    }

private void loadUsers() {
    List<UserEntity> users = db.userDao().getAllUsers();
    adapter.submitList(users);

    if (users.isEmpty()) {
        recyclerUsers.setVisibility(View.GONE);
        txtInstructions.setVisibility(View.GONE);
        txtEmptyState.setVisibility(View.VISIBLE);
    } else {
        recyclerUsers.setVisibility(View.VISIBLE);
        txtInstructions.setVisibility(View.VISIBLE);
        txtEmptyState.setVisibility(View.GONE);
    }
}

private void handleUserLongPress(UserEntity user) {
    if (user.email != null && user.email.equals(loggedInEmail)) {
        Toast.makeText(this, R.string.cannot_delete_logged_user, Toast.LENGTH_SHORT).show();
        return;
    }

    if (user.email == null || user.email.isEmpty()) {
        Toast.makeText(this, R.string.user_email_missing, Toast.LENGTH_SHORT).show();
        return;
    }

    new AlertDialog.Builder(this)
            .setTitle(R.string.delete_user_title)
            .setMessage(getString(R.string.delete_user_message, user.email))
            .setPositiveButton(R.string.delete, (dialog, which) -> {
                db.userDao().deleteByEmail(user.email);
                loadUsers();
                Toast.makeText(this, R.string.user_deleted, Toast.LENGTH_SHORT).show();
            })
            .setNegativeButton(android.R.string.cancel, null)
            .show();
}
}
