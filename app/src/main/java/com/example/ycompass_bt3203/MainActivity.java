package com.example.ycompass_bt3203;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;



        });
        EditText prelim= findViewById(R.id.prelim);
        EditText midterm= findViewById(R.id.midterm);
        EditText prefinal= findViewById(R.id.prefinal);
        EditText finals= findViewById(R.id.finals);
        TextView result = findViewById(R.id.result);
        Button compute = findViewById(R.id.compute);
        compute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double p = Double.parseDouble(prelim.getText().toString());
                double m = Double.parseDouble(midterm.getText().toString());
                double pf = Double.parseDouble(prefinal.getText().toString());
                double f = Double.parseDouble(finals.getText().toString());


                double finalAverage = (p * 0.20) + (m * 0.20) + (pf * 0.20) + (f * 0.40);
                result.setText(String.valueOf(finalAverage));
            }
        });
        Button clear = findViewById(R.id.Clear);
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                prelim.setText("");
                midterm.setText("");
                prefinal.setText("");
                finals.setText("");
                result.setText("00");

            }
        });
    }

    private void computeGrades() {

            // Get text from input fields


    }
    private void clearall(){

    }
}