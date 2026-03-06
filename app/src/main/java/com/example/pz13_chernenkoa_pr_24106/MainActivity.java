package com.example.pz13_chernenkoa_pr_24106;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public boolean started = false;
    public boolean finished = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        setContentView(R.layout.racepage);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    @SuppressLint("SetTextI18n")
    public void Start(View view) {
        Button button = findViewById(R.id.button3);

        if (!finished) {
            if (!started) {
                button.setBackgroundColor(Color.RED);
                button.setText("Nayaa");
                started = true;
            } else {
                button.setBackgroundColor(Color.GREEN);
                button.setText("Ctapt");
                started = false;
            }
        } else {
            Intent intent = new Intent(MainActivity.this, MainActivity.class);
            startActivity(intent);
        }
    }

    public void Drive1(View view) {
        Button button = findViewById(R.id.button3);
        View Car = findViewById(R.id.imageView3);
        TextView result = findViewById(R.id.textView);

        if (started && !finished) {
            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) Car.getLayoutParams();
            margin.leftMargin += 40;
            margin.rightMargin -= 40;
            Car.requestLayout();

            // ФИНИШ ПО ЛЕВОМУ ОТСТУПУ (машина 1)
            if (margin.leftMargin >= 400) {
                result.setVisibility(View.VISIBLE);
                result.setText("🏆 ПОБЕДА 1 ИГРОКА! 🏆");
                result.setTextSize(30);
                result.setTextColor(Color.RED);
                button.setText("Заново");
                result.setTextColor(0xffe91e63);
                finished = true;
            }
        }
    }

    public void Drive2(View view) {
        Button button = findViewById(R.id.button3);
        View Car = findViewById(R.id.imageView4);
        TextView result = findViewById(R.id.textView);

        if (started && !finished) {
            ViewGroup.MarginLayoutParams margin = (ViewGroup.MarginLayoutParams) Car.getLayoutParams();
            margin.leftMargin += 40;
            margin.rightMargin -= 40;
            Car.requestLayout();

            // ФИНИШ ПО ЛЕВОМУ ОТСТУПУ (машина 2)
            if (margin.leftMargin >= 400) {
                result.setVisibility(View.VISIBLE);
                result.setText("🏆 ПОБЕДА 2 ИГРОКА! 🏆");
                result.setTextSize(30);
                result.setTextColor(Color.RED);
                button.setText("Заново");
                result.setTextColor(0xff2196F3);
                finished = true;
            }
        }
    }
}
