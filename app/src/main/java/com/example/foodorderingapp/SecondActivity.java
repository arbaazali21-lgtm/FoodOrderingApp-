package com.example.foodorderingapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvDetails = findViewById(R.id.tvDetails);

        String name = getIntent().getStringExtra("name");
        String phone = getIntent().getStringExtra("phone");
        String email = getIntent().getStringExtra("email");
        String food = getIntent().getStringExtra("food");

        String details =
                "Customer Name: " + name +
                        "\nPhone Number: " + phone +
                        "\nEmail Address: " + email +
                        "\nFood Item Ordered: " + food;

        tvDetails.setText(details);
    }
}