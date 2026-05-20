package com.example.hellotoast;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView detailsText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        detailsText = findViewById(R.id.detailsText);

        Intent intent = getIntent();

        double num1 = intent.getDoubleExtra("num1", 0);
        double num2 = intent.getDoubleExtra("num2", 0);
        double result = intent.getDoubleExtra("result", 0);

        String operation = intent.getStringExtra("operation");

        detailsText.setText(
                "First Number: " + num1 +
                        "\nSecond Number: " + num2 +
                        "\nResult: " + result +
                        "\nOperation: " + operation
        );
    }
}