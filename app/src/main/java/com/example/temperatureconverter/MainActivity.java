package com.example.temperatureconverter;

import android.os.Bundle;
import android.view.View;
import com.example.temperatureconverter.databinding.ActivityMainBinding;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

    public void onClick (View v) {
        convertTemp();
    }

    private void convertTemp() {
        String fText = binding.editF.getText().toString().trim();
        String cText = binding.editC.getText().toString().trim();

        boolean hasF = !fText.isEmpty();
        boolean hasC = !cText.isEmpty();

        if (hasF) {
            double f = Double.parseDouble(fText);
            double c = (f - 32) * 5 / 9;

            binding.editC.setText(String.format("%.2f", c));
        } else if (hasC) {
            double c = Double.parseDouble(cText);
            double f = (c * 9 / 5) + 32;

            binding.editF.setText(String.format("%.2f", f));
        }
    }
}