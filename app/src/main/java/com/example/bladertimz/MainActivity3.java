package com.example.bladertimz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    Button buttonMenu, buttonStats, buttonCheck3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        buttonMenu = findViewById(R.id.buttonMenu);
        buttonStats = findViewById(R.id.buttonStats);
        buttonCheck3 = findViewById(R.id.buttonCheck3);

        buttonMenu.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        buttonStats.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity2.class)));

        buttonCheck3.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity4.class)));
    }
}