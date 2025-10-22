package com.example.intentyextra4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView infoText = findViewById(R.id.infoText);

        Intent intent = getIntent();
        String name = intent.getStringExtra(MainActivity.EXTRA_NAME);
        int age = intent.getIntExtra(MainActivity.EXTRA_AGE, 0);

        infoText.setText("Imię: " + name + ", Wiek: " + age);
    }
}