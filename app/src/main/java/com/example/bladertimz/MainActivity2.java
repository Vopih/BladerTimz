package com.example.bladertimz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    Button buttonBack, buttonEvents2, buttonCheck2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        buttonBack = findViewById(R.id.buttonBack);
        buttonEvents2 = findViewById(R.id.buttonEvents2);
        buttonCheck2 = findViewById(R.id.buttonCheck2);

        buttonBack.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        buttonEvents2.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity3.class)));

        buttonCheck2.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity4.class)));
    }
}