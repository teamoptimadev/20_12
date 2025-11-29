package com.example.a20_12;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    TextView textStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        textStatus = findViewById(R.id.textStatus);

        boolean status = getIntent().getBooleanExtra("status", false);

        if (status) {
            textStatus.setText("Login Successful");
        } else {
            textStatus.setText("Login Failed");
        }
    }
}
