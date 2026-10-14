package com.acme.finance.regreport.validation.mapping;

public record MinimumCappedValidationThresholdAdjuster(double minimum) implements CappedValidationThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedValidationThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
