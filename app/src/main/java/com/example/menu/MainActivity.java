package com.example.menu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import com.example.menu.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationView;
import androidx.drawerlayout.widget.DrawerLayout;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

//    private ActivityMainBinding binding;
//    private DrawerLayout drawerLayout;
//    private NavigationView navView;
//
//    private double currentNumber = 0;
//    private double storedNumber = 0;
//    private String operation = "";
//    private boolean isOperationClicked = false;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        binding = ActivityMainBinding.inflate(getLayoutInflater());
//        setContentView(binding.getRoot());
//
//        drawerLayout = binding.drawerLayout;
//        navView = binding.navView;
//
//        // Инициализация калькулятора
//        initCalculator();
//
//        // Настройка навигационного меню
//        navView.setNavigationItemSelectedListener(item -> {
//            int id = item.getItemId();
//            if (id == R.id.nav_about) {
//                startActivity(new Intent(this, AboutActivity.class));
//                drawerLayout.closeDrawers();
//            } else if (id == R.id.nav_exit) {
//                finish();
//            }
//            return true;
//        });
//    }
//
//    private void initCalculator() {
//        binding.tvResult.setText("0");
//
//        // Обработчики кнопок
//        binding.btnClear.setOnClickListener(v -> resetCalculator());
//        binding.btnDivide.setOnClickListener(v -> setOperation("/"));
//        // Добавьте остальные кнопки (*, -, +, =) аналогично
//    }
//
//    private void resetCalculator() {
//        currentNumber = 0;
//        storedNumber = 0;
//        operation = "";
//        isOperationClicked = false;
//        binding.tvResult.setText("0");
//    }
//
//    private void setOperation(String op) {
//        if (!binding.tvResult.getText().toString().equals("0") || !operation.isEmpty()) {
//            storedNumber = Double.parseDouble(binding.tvResult.getText().toString());
//            operation = op;
//            isOperationClicked = true;
//        }
//    }

    // Добавьте методы для обработки цифр и вычисления результата
    private ActivityMainBinding binding;
    private DrawerLayout drawerLayout;
    private NavigationView navView;

    private double currentNumber = 0;
    private double storedNumber = 0;
    private String operation = "";
    private boolean isOperationClicked = false;
    private boolean isDecimalAdded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        drawerLayout = binding.drawerLayout;
        navView = binding.navView;

        // Инициализация калькулятора
        initCalculator();

        // Настройка навигационного меню
        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_about) {
                startActivity(new Intent(this, AboutActivity.class));
                drawerLayout.closeDrawers();
            } else if (id == R.id.nav_exit) {
                finish();
            }
            return true;
        });
    }

    private void initCalculator() {
        binding.tvResult.setText("0");

        // Обработчики числовых кнопок (0–9)
        setNumberButtonClickListener(binding.btn0, "0");
        setNumberButtonClickListener(binding.btn1, "1");
        setNumberButtonClickListener(binding.btn2, "2");
        setNumberButtonClickListener(binding.btn3, "3");
        setNumberButtonClickListener(binding.btn4, "4");
        setNumberButtonClickListener(binding.btn5, "5");
        setNumberButtonClickListener(binding.btn6, "6");
        setNumberButtonClickListener(binding.btn7, "7");
        setNumberButtonClickListener(binding.btn8, "8");
        setNumberButtonClickListener(binding.btn9, "9");

        // Кнопка точки (десятичный разделитель)
        binding.btnPoint.setOnClickListener(v -> {
            if (!isDecimalAdded) {
                if (binding.tvResult.getText().toString().equals("0")) {
                    binding.tvResult.setText("0.");
                } else {
                    binding.tvResult.append(".");
                }
                isDecimalAdded = true;
            }
        });

        // Операции
        binding.btnPlus.setOnClickListener(v -> setOperation("+"));
        binding.btnMinus.setOnClickListener(v -> setOperation("-"));
        binding.btnMultiply.setOnClickListener(v -> setOperation("*"));
        binding.btnDivide.setOnClickListener(v -> setOperation("/"));

        // Кнопка равно
        binding.btnEqual.setOnClickListener(v -> calculateResult());

        // Кнопка сброса
        binding.btnClear.setOnClickListener(v -> resetCalculator());
    }

    // Метод для обработки нажатия числовых кнопок
    private void setNumberButtonClickListener(Button button, String digit) {
        button.setOnClickListener(v -> {
            String currentText = binding.tvResult.getText().toString();

            if (currentText.equals("0") || isOperationClicked) {
                binding.tvResult.setText(digit);
                isOperationClicked = false;
            } else {
                binding.tvResult.append(digit);
            }
        });
    }

    // Установка операции
    private void setOperation(String op) {
        if (!binding.tvResult.getText().toString().equals("0")) {
            storedNumber = Double.parseDouble(binding.tvResult.getText().toString());
            operation = op;
            isOperationClicked = true;
            isDecimalAdded = false; // Сбрасываем флаг десятичной точки
        }
    }

    // Вычисление результата
    private void calculateResult() {
        if (!operation.isEmpty() && !binding.tvResult.getText().toString().equals("0")) {
            currentNumber = Double.parseDouble(binding.tvResult.getText().toString());

            switch (operation) {
                case "+":
                    currentNumber = storedNumber + currentNumber;
                    break;
                case "-":
                    currentNumber = storedNumber - currentNumber;
                    break;
                case "*":
                    currentNumber = storedNumber * currentNumber;
                    break;
                case "/":
                    if (currentNumber != 0) {
                        currentNumber = storedNumber / currentNumber;
                    } else {
                        binding.tvResult.setText("Error");
                        return;
                    }
                    break;
            }

            // Форматируем результат (убираем .0 для целых чисел)
            if (currentNumber == (long) currentNumber) {
                binding.tvResult.setText(String.valueOf((long) currentNumber));
            } else {
                binding.tvResult.setText(String.valueOf(currentNumber));
            }

            operation = ""; // Очищаем операцию
            isDecimalAdded = String.valueOf(currentNumber).contains(".");
        }
    }

    // Сброс калькулятора
    private void resetCalculator() {
        currentNumber = 0;
        storedNumber = 0;
        operation = "";
        isOperationClicked = false;
        isDecimalAdded = false;
        binding.tvResult.setText("0");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}