package com.example.hellotoast;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    Button add, sub, mul, div;
    TextView result;

    double n1, n2, res;
    String operation = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);

        add = findViewById(R.id.btnAdd);
        sub = findViewById(R.id.btnSub);
        mul = findViewById(R.id.btnMul);
        div = findViewById(R.id.btnDiv);

        result = findViewById(R.id.resultText);

        // Restore saved state
        if (savedInstanceState != null) {

            num1.setText(savedInstanceState.getString("num1"));
            num2.setText(savedInstanceState.getString("num2"));
            result.setText(savedInstanceState.getString("result"));

            operation = savedInstanceState.getString("operation");

            n1 = savedInstanceState.getDouble("n1");
            n2 = savedInstanceState.getDouble("n2");
            res = savedInstanceState.getDouble("res");
        }

        // ADD
        add.setOnClickListener(v -> {

            resetButtonColors();
            add.setBackgroundColor(Color.RED);

            n1 = Double.parseDouble(num1.getText().toString());
            n2 = Double.parseDouble(num2.getText().toString());

            res = n1 + n2;
            operation = "ADD";

            result.setText(String.valueOf(res));
            result.setTextColor(Color.RED);
        });

        // SUB
        sub.setOnClickListener(v -> {

            resetButtonColors();
            sub.setBackgroundColor(Color.BLUE);

            n1 = Double.parseDouble(num1.getText().toString());
            n2 = Double.parseDouble(num2.getText().toString());

            res = n1 - n2;
            operation = "SUB";

            result.setText(String.valueOf(res));
            result.setTextColor(Color.BLUE);
        });

        // MUL
        mul.setOnClickListener(v -> {

            resetButtonColors();
            mul.setBackgroundColor(Color.GREEN);

            n1 = Double.parseDouble(num1.getText().toString());
            n2 = Double.parseDouble(num2.getText().toString());

            res = n1 * n2;
            operation = "MUL";

            result.setText(String.valueOf(res));
            result.setTextColor(Color.GREEN);
        });

        // DIV
        div.setOnClickListener(v -> {

            resetButtonColors();
            div.setBackgroundColor(Color.YELLOW);

            n1 = Double.parseDouble(num1.getText().toString());
            n2 = Double.parseDouble(num2.getText().toString());

            res = n1 / n2;
            operation = "DIV";

            result.setText(String.valueOf(res));
            result.setTextColor(Color.YELLOW);
        });

        // Open ResultActivity
        result.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);

            intent.putExtra("num1", n1);
            intent.putExtra("num2", n2);
            intent.putExtra("result", res);
            intent.putExtra("operation", operation);

            startActivity(intent);
        });
    }

    // Reset button colors
    private void resetButtonColors() {

        add.setBackgroundColor(Color.LTGRAY);
        sub.setBackgroundColor(Color.LTGRAY);
        mul.setBackgroundColor(Color.LTGRAY);
        div.setBackgroundColor(Color.LTGRAY);
    }

    // Save state on rotation
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString("num1", num1.getText().toString());
        outState.putString("num2", num2.getText().toString());
        outState.putString("result", result.getText().toString());

        outState.putString("operation", operation);

        outState.putDouble("n1", n1);
        outState.putDouble("n2", n2);
        outState.putDouble("res", res);
    }
}