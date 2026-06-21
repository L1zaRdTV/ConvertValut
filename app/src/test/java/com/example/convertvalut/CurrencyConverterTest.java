package com.example.convertvalut;

import java.math.BigDecimal;

public class CurrencyConverterTest {
    public static void main(String[] args) {
        assertEquals("90.00", CurrencyConverter.convert(money("1"), "USD", "RUB", money("90"), money("100")).toPlainString());
        assertEquals("0.90", CurrencyConverter.convert(money("1"), "USD", "EUR", money("90"), money("100")).toPlainString());
        assertEquals("7.00", CurrencyConverter.convert(money("7"), "USD", "USD", money("90"), money("100")).toPlainString());
        assertThrows(() -> CurrencyConverter.convert(money("-1"), "RUB", "USD", money("90"), money("100")));
        assertThrows(() -> CurrencyConverter.convert(money("1"), "RUB", "USD", money("0"), money("100")));
        System.out.println("All CurrencyConverter tests passed");
    }

    private static BigDecimal money(String value) {
        return new BigDecimal(value);
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    private static void assertThrows(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }
}
