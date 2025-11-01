package com.example.hw3;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvInput;

    private String currentInput = "";
    private double firstValue = 0;
    private String currentOperation = null;
    private boolean isOperationClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInput = findViewById(R.id.tvInput);

        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                R.id.btn8, R.id.btn9, R.id.btnDot
        };

        // Устанавливаем слушатели для всех числовых кнопок
        for (int id : numberIds) {
            findViewById(id).setOnClickListener(this);
        }

        // Кнопки действий
        findViewById(R.id.btnAC).setOnClickListener(v -> clear());
        findViewById(R.id.btnPlus).setOnClickListener(v -> setOperation("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperation("-"));
        findViewById(R.id.btnEqual).setOnClickListener(v -> calculateResult());
    }

    @Override
    public void onClick(View v) {
        Button button = (Button) v;
        String value = button.getText().toString();

        if (isOperationClicked) {
            currentInput = "";
            isOperationClicked = false;
        }

        if (value.equals(",")) {
            // Добавляем только одну запятую
            if (!currentInput.contains(",")) {
                if (currentInput.isEmpty()) currentInput = "0";
                currentInput += ",";
            }
        } else {
            // Убираем ведущий ноль
            if (currentInput.equals("0")) currentInput = "";
            currentInput += value;
        }

        tvInput.setText(currentInput);
    }

    private void setOperation(String operation) {
        try {
            firstValue = Double.parseDouble(currentInput.replace(",", "."));
        } catch (Exception e) {
            firstValue = 0;
        }
        currentOperation = operation;
        isOperationClicked = true;
    }

    private void calculateResult() {
        if (currentOperation == null || currentInput.isEmpty()) return;

        double secondValue;
        try {
            secondValue = Double.parseDouble(currentInput.replace(",", "."));
        } catch (Exception e) {
            secondValue = 0;
        }

        double result = 0;
        switch (currentOperation) {
            case "+": result = firstValue + secondValue; break;
            case "-": result = firstValue - secondValue; break;
        }

        // Форматируем вывод
        if (result == (long) result)
            tvInput.setText(String.valueOf((long) result));
        else
            tvInput.setText(String.valueOf(result).replace(".", ","));

        // Сохраняем результат как текущее число
        currentInput = tvInput.getText().toString();
        currentOperation = null;
    }

    private void clear() {
        currentInput = "0";
        firstValue = 0;
        currentOperation = null;
        tvInput.setText("0");
    }
}

