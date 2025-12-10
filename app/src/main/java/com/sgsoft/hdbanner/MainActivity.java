package com.sgsoft.hdbanner;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCalories, editTextMinutes;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textCalPerMinXResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCalories = findViewById(R.id.editTextCalories);
        editTextMinutes = findViewById(R.id.editTextMinutes);
        btnCalc = findViewById(R.id.btnCalculateCalPerMinX);
        btnCopy = findViewById(R.id.btnCopyCalPerMinX);
        btnShare = findViewById(R.id.btnShareCalPerMinX);
        btnReset = findViewById(R.id.btnResetCalPerMinX);
        resultCard = findViewById(R.id.resultCardCalPerMinX);
        textCalPerMinXResult = findViewById(R.id.textCalPerMinXResult);

        resultCard.setVisibility(View.VISIBLE);
        textCalPerMinXResult.setText("Calories per minute will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCalPerMinX();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateCalPerMinX() {
        String calStr = editTextCalories.getText().toString().trim();
        String minStr = editTextMinutes.getText().toString().trim();

        if (calStr.isEmpty() || minStr.isEmpty()) {
            Toast.makeText(this, "Enter both calories and minutes.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double calories = Double.parseDouble(calStr);
            double minutes = Double.parseDouble(minStr);

            if (calories < 0 || minutes <= 0) {
                Toast.makeText(this, "Calories must be non-negative, minutes positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double calPerMin = calories / minutes;
            resultText = "Calories per minute: " + format.format(calPerMin);
            textCalPerMinXResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CalPerMinX Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextCalories.setText("");
        editTextMinutes.setText("");
        resultText = "";
        textCalPerMinXResult.setText("Calories per minute will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}