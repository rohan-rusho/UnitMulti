package com.superjungle.roleworld;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextValue;
    private Spinner spinnerMultiplier;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textUnitMultiResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    private final String[] multiplierLabels = {
            "×2", "×10", "×100", "×1000", "×0.5", "×0.01"
    };
    private final double[] multiplierValues = {
            2.0, 10.0, 100.0, 1000.0, 0.5, 0.01
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextValue = findViewById(R.id.editTextValue);
        spinnerMultiplier = findViewById(R.id.spinnerMultiplier);
        btnCalc = findViewById(R.id.btnCalculateUnitMulti);
        btnCopy = findViewById(R.id.btnCopyUnitMulti);
        btnShare = findViewById(R.id.btnShareUnitMulti);
        btnReset = findViewById(R.id.btnResetUnitMulti);
        resultCard = findViewById(R.id.resultCardUnitMulti);
        textUnitMultiResult = findViewById(R.id.textUnitMultiResult);

        resultCard.setVisibility(View.VISIBLE);
        textUnitMultiResult.setText("Answer will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        // Set up spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, multiplierLabels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMultiplier.setAdapter(adapter);
        spinnerMultiplier.setSelection(0);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateUnitMulti();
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

    private void calculateUnitMulti() {
        String numStr = editTextValue.getText().toString().trim();
        if (numStr.isEmpty()) {
            Toast.makeText(this, "Please enter a number.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double number = Double.parseDouble(numStr);
            int index = spinnerMultiplier.getSelectedItemPosition();
            double factor = multiplierValues[index];
            double result = number * factor;

            resultText = format.format(number) + " " + multiplierLabels[index] +
                    " = " + format.format(result);
            textUnitMultiResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
            // Do not clear input
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("UnitMulti Result", resultText);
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
        editTextValue.setText("");
        spinnerMultiplier.setSelection(0);
        resultText = "";
        textUnitMultiResult.setText("Answer will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}