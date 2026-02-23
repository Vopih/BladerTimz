package com.example.bladertimz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity4 extends AppCompatActivity {

    Button buttonMenu, buttonStats, buttonEvents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        buttonMenu = findViewById(R.id.buttonMenu);
        buttonStats = findViewById(R.id.buttonStats);
        buttonEvents = findViewById(R.id.buttonEvents);

        buttonMenu.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        buttonStats.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity2.class)));

        buttonEvents.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity3.class)));
    }
}