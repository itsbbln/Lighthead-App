package com.example.lightheadapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    Button changeButton, startEndButton;
    ConstraintLayout bgElement;

    Handler handler = new Handler();
    boolean isRunning = false;  // flag para kahibalo kung nag loop ba
    int colorIndex = 0;         // track unsa nga color na display

    // list of colors to cycle
    int[] colors = {Color.RED, Color.BLUE, Color.WHITE};

    Runnable colorRunnable = new Runnable() {
        @Override
        public void run() {
            if (isRunning) {
                // set next color
                bgElement.setBackgroundColor(colors[colorIndex]);
                colorIndex = (colorIndex + 1) % colors.length;

                // balik after 1 second
                handler.postDelayed(this, 1000);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgElement = findViewById(R.id.activity_main);
        bgElement.setBackgroundColor(Color.WHITE);

        changeButton = findViewById(R.id.button);
        startEndButton = findViewById(R.id.start_end);

        // manual change (same as before)
        changeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int currentColor = ((ColorDrawable) bgElement.getBackground()).getColor();
                if (currentColor == Color.RED) {
                    bgElement.setBackgroundColor(Color.BLUE);
                } else if (currentColor == Color.BLUE) {
                    bgElement.setBackgroundColor(Color.WHITE);
                } else {
                    bgElement.setBackgroundColor(Color.RED);
                }
            }
        });

        // start/stop auto loop
        startEndButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isRunning) {
                    // START
                    isRunning = true;
                    startEndButton.setText("END");
                    handler.post(colorRunnable);
                } else {
                    // END
                    isRunning = false;
                    startEndButton.setText("START");
                    handler.removeCallbacks(colorRunnable);
                }
            }
        });
    }
}