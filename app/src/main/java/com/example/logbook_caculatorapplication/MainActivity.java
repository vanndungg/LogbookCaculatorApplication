package com.example.logbook_caculatorapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstOperand = 0;
    private boolean isNewCalculation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        setupListeners();
    }

    private void setupListeners() {
        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberListener = view -> {
            Button btn = (Button) view;
            if (isNewCalculation) {
                currentInput = "";
                isNewCalculation = false;
            }
            currentInput += btn.getText().toString();
            updateDisplay(currentInput);
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberListener);
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (isNewCalculation) {
                currentInput = "0.";
                isNewCalculation = false;
            } else if (!currentInput.contains(".")) {
                currentInput += ".";
            }
            updateDisplay(currentInput);
        });

        View.OnClickListener opListener = view -> {
            Button btn = (Button) view;
            if (!currentInput.isEmpty()) {
                firstOperand = Double.parseDouble(currentInput);
            }
            operator = btn.getText().toString();
            isNewCalculation = true;
        };

        findViewById(R.id.btnAdd).setOnClickListener(opListener);
        findViewById(R.id.btnSub).setOnClickListener(opListener);
        findViewById(R.id.btnMul).setOnClickListener(opListener);
        findViewById(R.id.btnDiv).setOnClickListener(opListener);

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculateResult());

        findViewById(R.id.btnC).setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            firstOperand = 0;
            isNewCalculation = true;
            updateDisplay("0");
        });

        findViewById(R.id.btnDel).setOnClickListener(v -> {
            if (!currentInput.isEmpty() && !isNewCalculation) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                updateDisplay(currentInput.isEmpty() ? "0" : currentInput);
            }
        });

        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double value = Double.parseDouble(currentInput);
                value = value / 100;
                currentInput = String.valueOf(value);
                updateDisplay(formatResult(value));
                isNewCalculation = true;
            }
        });
    }

    private void calculateResult() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;
        double secondOperand = Double.parseDouble(currentInput);
        double result = 0;
        switch (operator) {
            case "+": result = firstOperand + secondOperand; break;
            case "-": result = firstOperand - secondOperand; break;
            case "*": result = firstOperand * secondOperand; break;
            case "/":
                if (secondOperand == 0) {
                    updateDisplay("Error");
                    isNewCalculation = true;
                    return;
                }
                result = firstOperand / secondOperand;
                break;
        }
        updateDisplay(formatResult(result));
        currentInput = String.valueOf(result);
        operator = "";
        isNewCalculation = true;
    }

    private void updateDisplay(String text) {
        tvDisplay.setText(text);
    }

    private String formatResult(double val) {
        if(val == (long) val) {
            return String.format("%d", (long)val);
        } else {
            java.text.DecimalFormat formatter = new java.text.DecimalFormat("#.########");
            return formatter.format(val);
        }
    }
}