java package com.example.calculator;

/**
 * Простой калькулятор с четырьмя арифметическими операциями.
 */
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Деление первого числа на второе.
     *
     * @throws ArithmeticException если делитель равен нулю
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль невозможно");
        }
        return a / b;
    }
}
