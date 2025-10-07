package com.anyuniqname.simplecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView textViewResult;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewResult = findViewById(R.id.textViewResult);

        int[] numberButtonIds = {
                R.id.button0, R.id.button1, R.id.button2, R.id.button3, R.id.button4,
                R.id.button5, R.id.button6, R.id.button7, R.id.button8, R.id.button9
        };

        View.OnClickListener numberClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button button = (Button) v;
                currentInput += button.getText().toString();
                textViewResult.setText(currentInput);
            }
        };

        for (int id : numberButtonIds) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        // Operator Buttons
        View.OnClickListener operatorClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentInput.isEmpty()) {
                    textViewResult.setText("Enter Number First");
                    return;
                }

                firstNumber = Double.parseDouble(currentInput);
                currentInput = "";

                int id = v.getId();
                if (id == R.id.buttonAdd) {
                    operator = "+";
                } else if (id == R.id.buttonSubtract) {
                    operator = "-";
                } else if (id == R.id.buttonMultiply) {
                    operator = "*";
                } else if (id == R.id.buttonDivide) {
                    operator = "/";
                }
            }
        };

        findViewById(R.id.buttonAdd).setOnClickListener(operatorClickListener);
        findViewById(R.id.buttonSubtract).setOnClickListener(operatorClickListener);
        findViewById(R.id.buttonMultiply).setOnClickListener(operatorClickListener);
        findViewById(R.id.buttonDivide).setOnClickListener(operatorClickListener);

        // Equals Button
        View.OnClickListener equalClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentInput.isEmpty()) {
                    textViewResult.setText("Enter Number");
                    return;
                }
                if (operator.isEmpty()) {
                    textViewResult.setText("Select Operator");
                    return;
                }

                double secondNumber = Double.parseDouble(currentInput);
                double result = 0;

                if (operator.equals("+")) {
                    result = firstNumber + secondNumber;
                } else if (operator.equals("-")) {
                    result = firstNumber - secondNumber;
                } else if (operator.equals("*")) {
                    result = firstNumber * secondNumber;
                } else if (operator.equals("/")) {
                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    } else {
                        textViewResult.setText("Error: Divide by Zero");
                        return;
                    }
                }

                textViewResult.setText(String.valueOf(result));
                currentInput = String.valueOf(result);
                operator = "";
            }
        };

        findViewById(R.id.buttonEquals).setOnClickListener(equalClickListener);

        // Clear Button
        findViewById(R.id.buttonClear).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentInput = "";
                operator = "";
                firstNumber = 0;
                textViewResult.setText("0");
            }
        });

        // Delete Button
        findViewById(R.id.buttonDelete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!currentInput.isEmpty()) {
                    currentInput = currentInput.substring(0, currentInput.length() - 1);
                    textViewResult.setText(currentInput.isEmpty() ? "0" : currentInput);
                }
            }
        });
    }
}
