package com.example.androidproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class tripPage extends AppCompatActivity {

    private static final String PREF_NAME = "MyAppPrefs";
    Users loggedUser;

    Button searchbtn;
    Button back;
    TextView titel, flightsText;
    Spinner spinnerFrom, spinnerTo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.trip_page);

        titel = findViewById(R.id.wel);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        searchbtn = findViewById(R.id.Searchbtn);
        flightsText = findViewById(R.id.flights);
        back = findViewById(R.id.back);

        back.setOnClickListener(e->{

            finish();

        });


        String[] countries = {"Palestine🇵🇸", "Jordan🇯🇴",
                "Egypt🇪🇬", "USA🇺🇸",
                "UK🇬🇧", "Kuwait🇰🇼"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                countries
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);


        searchbtn.setOnClickListener(v -> {

            String from = spinnerFrom.getSelectedItem().toString();
            String to = spinnerTo.getSelectedItem().toString();


            from = from.replaceAll("[^A-Za-z]", "");
            to = to.replaceAll("[^A-Za-z]", "");

            String[] flights = getResources().getStringArray(R.array.flights_list);

            StringBuilder result = new StringBuilder();

            for (String f : flights) {
                if (f.contains(from) && f.contains(to)) {
                    result.append(f).append("\n\n");
                }
            }

            if (result.length() == 0) {
                flightsText.setText("❌ No flights found from " + from + " to " + to);
            } else {
                flightsText.setText("✈ Available Flights:\n\n" + result);
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();

        SharedPreferences prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);

        String name = prefs.getString("name", null);

        if (name != null) {
            Toast.makeText(tripPage.this, "Welcome " + name, Toast.LENGTH_SHORT).show();
        } else {
            titel.setText("No user logged in");
        }
    }
}
