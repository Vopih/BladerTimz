package com.example.bladertimz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button buttonNext, buttonEvents, buttonCheck;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonNext = findViewById(R.id.buttonNext);
        buttonEvents = findViewById(R.id.buttonEvents);
        buttonCheck = findViewById(R.id.buttonCheck);

        buttonNext.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MainActivity2.class)));

        buttonEvents.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MainActivity3.class)));

        buttonCheck.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MainActivity4.class)));
    }
}