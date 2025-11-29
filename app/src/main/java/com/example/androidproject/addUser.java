package com.example.androidproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class addUser extends AppCompatActivity {

    EditText etId, etName, etPassword;
    Button btnSave;
    SharedPreferences pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add);

        etId = findViewById(R.id.edID);
        etName = findViewById(R.id.edName);
        etPassword = findViewById(R.id.edPass);
        btnSave = findViewById(R.id.savebtn);

        pref = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);

        btnSave.setOnClickListener(v -> {
            String id = etId.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || pass.isEmpty()) {
                Toast.makeText(addUser.this, "Fill all fields!", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences.Editor editor = pref.edit();
            editor.putString("new_user_id", id);
            editor.putString("new_user_name", name);
            editor.putString("new_user_pass", pass);
            editor.apply();

            Toast.makeText(addUser.this, "User saved!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
