package com.acme.finance.regreport.validation.segment;

public record MinimumValidationBaselineAdjuster(double minimum) implements ValidationBaselineStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
