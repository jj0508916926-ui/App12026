package com.example.a12_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView mathTV;
    private TextView xoTV;
    private Button goBtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mathTV=findViewById(R.id.tvMath);
        xoTV=findViewById(R.id.tvXO);
        goBtn=findViewById(R.id.btn_Go);
        mathTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mathTV.setAlpha(0.5f);
                xoTV.setAlpha(0f);
            }
        });
        xoTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mathTV.setAlpha(0f);
                xoTV.setAlpha(0.5f);
            }
        });


    }
}