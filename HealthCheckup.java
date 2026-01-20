package com.debzone.doctime;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HealthCheckup extends AppCompatActivity {

    Button Book1;
    Button Book2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_checkup);

        Book1 = findViewById(R.id.book_1);
        Book2 = findViewById(R.id.book_2);
        Book1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HealthCheckup.this,DiaQuentity.class);
                startActivity(intent);
            }
        });
        Book2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HealthCheckup.this,DiaQuentity.class);
                startActivity(intent);
            }
        });
    }
}