package com.acme.finance.regreport.validation.quota;

public record MinimumValidationBundleAdjuster(double minimum) implements ValidationBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
