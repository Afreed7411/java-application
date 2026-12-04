package com.classroom;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Addition returns the sum")
    void additionReturnsSum() {
        assertEquals(50, calculator.add(10, 20));
    }

    @Test
    @DisplayName("Subtraction returns the difference")
    void subtractionReturnsDifference() {
        assertEquals(10, calculator.subtract(20, 10));
    }

    @Test
    @DisplayName("Multiplication returns the product")
    void multiplicationReturnsProduct() {
        assertEquals(200, calculator.multiply(10, 20));
    }

    @Test
    @DisplayName("Division returns the quotient")
    void divisionReturnsQuotient() {
        assertEquals(5.0, calculator.divide(20, 4), 0.001);
    }

    @Test
    @DisplayName("Division by zero throws an exception")
    void divisionByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(10, 0));
    }
}
