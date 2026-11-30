package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int procentKwadratu = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView napis = findViewById(R.id.napis);
        TextView wartoscNapisu = findViewById(R.id.wartoscNapisu);
        SeekBar suwakNapisu = findViewById(R.id.suwakNapisu);

        View kwadrat = findViewById(R.id.kwadrat);
        TextView wartoscKwadratu = findViewById(R.id.wartoscKwadratu);
        Button przyciskMinus = findViewById(R.id.przyciskMinus);
        Button przyciskPlus = findViewById(R.id.przyciskPlus);

        suwakNapisu.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {@Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser){
                int alpha = progress * 255 / 100;
                napis.setTextColor(ColorUtils.setAlphaComponent(Color.BLACK, alpha));
                wartoscNapisu.setText(progress + "%");
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar){ }
            @Override public void onStopTrackingTouch(SeekBar seekBar){ }
        });

        przyciskMinus.setOnClickListener(v -> {
            procentKwadratu = Math.max(0, procentKwadratu - 10);
            kwadrat.setAlpha(procentKwadratu / 100f);
            wartoscKwadratu.setText(procentKwadratu + "%");
        });

        przyciskPlus.setOnClickListener(v -> {
            procentKwadratu = Math.min(100, procentKwadratu + 10);
            kwadrat.setAlpha(procentKwadratu);
            wartoscKwadratu.setText(procentKwadratu + "%");
        });
    }
}
