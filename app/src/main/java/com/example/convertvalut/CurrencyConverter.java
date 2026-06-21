package com.example.convertvalut;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class CurrencyConverter {
    public static final String RUB = "RUB";
    public static final String USD = "USD";
    public static final String EUR = "EUR";

    private CurrencyConverter() {
    }

    public static BigDecimal convert(
            BigDecimal amount,
            String sourceCurrency,
            String targetCurrency,
            BigDecimal usdToRub,
            BigDecimal eurToRub
    ) {
        validateAmount(amount);
        validateRate(usdToRub, "USD → RUB");
        validateRate(eurToRub, "EUR → RUB");

        if (sourceCurrency.equals(targetCurrency)) {
            return amount.setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal amountInRub = toRub(amount, sourceCurrency, usdToRub, eurToRub);
        return fromRub(amountInRub, targetCurrency, usdToRub, eurToRub)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Введите корректную неотрицательную сумму");
        }
    }

    public static void validateRate(BigDecimal rate, String name) {
        if (rate == null || rate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Курс " + name + " должен быть больше нуля");
        }
    }

    private static BigDecimal toRub(BigDecimal amount, String currency, BigDecimal usdToRub, BigDecimal eurToRub) {
        switch (currency) {
            case RUB:
                return amount;
            case USD:
                return amount.multiply(usdToRub);
            case EUR:
                return amount.multiply(eurToRub);
            default:
                throw new IllegalArgumentException("Неизвестная исходная валюта");
        }
    }

    private static BigDecimal fromRub(BigDecimal amountInRub, String currency, BigDecimal usdToRub, BigDecimal eurToRub) {
        switch (currency) {
            case RUB:
                return amountInRub;
            case USD:
                return amountInRub.divide(usdToRub, 8, RoundingMode.HALF_UP);
            case EUR:
                return amountInRub.divide(eurToRub, 8, RoundingMode.HALF_UP);
            default:
                throw new IllegalArgumentException("Неизвестная целевая валюта");
        }
    }
}
