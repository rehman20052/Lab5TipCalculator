package com.example.lab5tipcalculator1;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;

import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {

    // formatters
    private static final NumberFormat currency =
            NumberFormat.getCurrencyInstance();
    private static final NumberFormat percent =
            NumberFormat.getPercentInstance();

    // default tip percentage
    private final DoubleProperty tipValueProperty = new javafx.beans.property.SimpleDoubleProperty(0.15);

    @FXML
    private TextField amountTextField;

    @FXML
    private Label tipPercentageLabel;

    @FXML
    private Slider tipPercentageSlider;

    @FXML
    private TextField tipTextField;

    @FXML
    private TextField totalTextField;

    public void initialize() {
        currency.setRoundingMode(RoundingMode.HALF_UP);

<<<<<<< HEAD
        // Bind slider value (0–30) to tipValueProperty (0–1)
        tipValueProperty.bind(tipPercentageSlider.valueProperty().divide(100.0));

        // Bind the label text to show formatted percentage automatically
=======
        // 🔗 Bind slider value (0–30) to tipValueProperty (0–1)
        tipValueProperty.bind(tipPercentageSlider.valueProperty().divide(100.0));

        // 🔗 Bind the label text to show formatted percentage automatically
>>>>>>> 850a575f38b5f2d190fa77fef69a51356c497417
        tipPercentageLabel.textProperty().bind(
                Bindings.createStringBinding(
                        () -> percent.format(tipValueProperty.get()),
                        tipValueProperty
                )
        );

<<<<<<< HEAD
        // Listen to text changes in amount field and slider value
=======
        // 👂 Listen to text changes in amount field and slider value
>>>>>>> 850a575f38b5f2d190fa77fef69a51356c497417
        amountTextField.textProperty().addListener((obs, oldVal, newVal) -> calculate());
        tipPercentageSlider.valueProperty().addListener((obs, oldVal, newVal) -> calculate());
    }

    private void calculate() {
        try {
            double amount = Double.parseDouble(amountTextField.getText());
            BigDecimal billAmount = BigDecimal.valueOf(amount);
            BigDecimal tip = billAmount.multiply(BigDecimal.valueOf(tipValueProperty.get()));
            BigDecimal total = billAmount.add(tip);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (NumberFormatException ex) {
            tipTextField.setText("");
            totalTextField.setText("");
        }
    }
}
