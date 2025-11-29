package com.example.androidproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String PREF_NAME = "MyAppPrefs";

    ArrayList<Users> usersList;
    SharedPreferences sharedPreferences;
    TextView titel;
    EditText idEdit;
    EditText passEdit;
    Button loginBtn;

    Button add;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        titel = findViewById(R.id.title);
        idEdit = findViewById(R.id.etID);
        passEdit = findViewById(R.id.etPassword);
        loginBtn = findViewById(R.id.loginBtn);
        add = findViewById(R.id.add);

        add.setOnClickListener(e -> {

            Intent intent = new Intent(MainActivity.this, addUser.class);
            startActivity(intent);
        });



        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        usersList = new ArrayList<>();
        usersList.add(new Users("1230090", "pass1","ahmad"));
        usersList.add(new Users("1233419", "1234","mohammed"));
        usersList.add(new Users("1226231", "pass3","ali"));

        loginBtn.setOnClickListener(v -> {
            String id = idEdit.getText().toString().trim();
            String pass = passEdit.getText().toString().trim();

            Users user = null;
            for (Users u : usersList) {
                if (u.getId().equals(id) && u.getPassword().equals(pass)) {
                    user = u;
                    break;
                }
            }

            if (user == null) {
                Toast.makeText(MainActivity.this, "Invalid ID or password", Toast.LENGTH_SHORT).show();
                return;
            }


            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("id", user.getId());
            editor.putString("pass", user.getPassword());
            editor.putString("name", user.getName());
            editor.apply();


            Intent intent = new Intent(MainActivity.this, tripPage.class);
            startActivity(intent);
        });

    }

    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences pref = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);

        String id = pref.getString("new_user_id", null);
        String name = pref.getString("new_user_name", null);
        String pass = pref.getString("new_user_pass", null);

        if (id != null && name != null && pass != null) {

            usersList.add(new Users(id, pass, name));


            SharedPreferences.Editor editor = pref.edit();
            editor.remove("new_user_id");
            editor.remove("new_user_name");
            editor.remove("new_user_pass");
            editor.apply();

            Toast.makeText(this, "New user added!", Toast.LENGTH_SHORT).show();
        }
    }






}
