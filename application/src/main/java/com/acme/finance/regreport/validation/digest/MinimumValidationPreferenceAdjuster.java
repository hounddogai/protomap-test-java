package com.acme.finance.regreport.validation.digest;

public record MinimumValidationPreferenceAdjuster(double minimum) implements ValidationPreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
