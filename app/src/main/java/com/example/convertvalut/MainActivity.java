package com.example.convertvalut;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import java.math.BigDecimal;

public class MainActivity extends Activity {
    private static final String[] CURRENCIES = {
            CurrencyConverter.RUB,
            CurrencyConverter.USD,
            CurrencyConverter.EUR
    };

    private EditText amountInput;
    private EditText usdRateInput;
    private EditText eurRateInput;
    private Spinner sourceSpinner;
    private Spinner targetSpinner;
    private TextView resultText;
    private TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Конвертер валют");
        setContentView(createContentView());
    }

    private View createContentView() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int padding = dp(20);
        root.setPadding(padding, padding, padding, padding);

        root.addView(label("Сумма"));
        amountInput = decimalInput("Например: 100");
        root.addView(amountInput);

        root.addView(label("Исходная валюта"));
        sourceSpinner = currencySpinner(1);
        root.addView(sourceSpinner);

        root.addView(label("Целевая валюта"));
        targetSpinner = currencySpinner(2);
        root.addView(targetSpinner);

        root.addView(label("Курс USD → RUB"));
        usdRateInput = decimalInput("90.00");
        usdRateInput.setText("90.00");
        root.addView(usdRateInput);

        root.addView(label("Курс EUR → RUB"));
        eurRateInput = decimalInput("100.00");
        eurRateInput.setText("100.00");
        root.addView(eurRateInput);

        Button convertButton = new Button(this);
        convertButton.setText("Конвертировать");
        convertButton.setOnClickListener(v -> convert());
        root.addView(convertButton);

        resultText = label("Результат появится здесь");
        resultText.setTextSize(20);
        root.addView(resultText);

        errorText = label("");
        errorText.setTextColor(0xFFD32F2F);
        root.addView(errorText);

        return root;
    }

    private Spinner currencySpinner(int selectedIndex) {
        Spinner spinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, CURRENCIES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setSelection(selectedIndex);
        return spinner;
    }

    private EditText decimalInput(String hint) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL | InputType.TYPE_NUMBER_FLAG_SIGNED);
        return input;
    }

    private TextView label(String text) {
        TextView label = new TextView(this);
        label.setText(text);
        label.setPadding(0, dp(8), 0, dp(4));
        return label;
    }

    private void convert() {
        errorText.setText("");
        resultText.setText("");

        try {
            BigDecimal amount = parseDecimal(amountInput, "Введите корректную неотрицательную сумму");
            CurrencyConverter.validateAmount(amount);

            BigDecimal usdToRub = parseDecimal(usdRateInput, "Введите корректный курс USD → RUB");
            BigDecimal eurToRub = parseDecimal(eurRateInput, "Введите корректный курс EUR → RUB");

            String sourceCurrency = sourceSpinner.getSelectedItem().toString();
            String targetCurrency = targetSpinner.getSelectedItem().toString();
            BigDecimal result = CurrencyConverter.convert(amount, sourceCurrency, targetCurrency, usdToRub, eurToRub);

            resultText.setText(amount + " " + sourceCurrency + " = " + result + " " + targetCurrency);
        } catch (IllegalArgumentException exception) {
            errorText.setText(exception.getMessage());
        }
    }

    private BigDecimal parseDecimal(EditText input, String errorMessage) {
        String value = input.getText().toString().trim().replace(',', '.');
        if (value.isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
