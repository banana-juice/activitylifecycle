package com.example.act_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText fnum, snum;
    TextView txtview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btadd = (Button) findViewById(R.id.btadd);
        Button btminus = (Button) findViewById(R.id.btminus);
        Button btmultiply = (Button) findViewById(R.id.btmultiply);
        Button btdivide = (Button) findViewById(R.id.btdivide);
        fnum = findViewById(R.id.fnum);
        snum = findViewById(R.id.snum);
        txtview = findViewById(R.id.txtview);

        btadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculate('+');
            }
        });

        btminus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculate('-');
            }
        });

        btmultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculate('*');
            }
        });

        btdivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculate('/');
            }
        });
    }

    private void calculate(char operator) {
        String fnumber = fnum.getText().toString();
        String snumber = snum.getText().toString();
        if (fnumber.isEmpty()) {
            Toast.makeText(MainActivity.this, "Input 1st number", Toast.LENGTH_SHORT).show();
        }
        else if (snumber.isEmpty()) {
            Toast.makeText(MainActivity.this, "Input 2nd number", Toast.LENGTH_SHORT).show();
        }
        else {
            double num1, num2;
            try {
                num1 = Double.parseDouble(fnumber);
                num2 = Double.parseDouble(snumber);
            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Invalid number", Toast.LENGTH_SHORT).show();
                return;
            }

            double result;
            if (operator == '+') {
                result = num1 + num2;
            }
            else if (operator == '-') {
                result = num1 - num2;
            }
            else if (operator == '*') {
                result = num1 * num2;
            }
            else {
                if (num2 == 0) {
                    Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = num1 / num2;
            }

            txtview.setText(format(result));
        }
    }

    // Shows 5 instead of 5.0, but keeps decimals like 2.5
    private String format(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
