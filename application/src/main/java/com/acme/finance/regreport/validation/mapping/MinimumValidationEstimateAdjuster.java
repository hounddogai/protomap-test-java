package com.acme.finance.regreport.validation.mapping;

public record MinimumValidationEstimateAdjuster(double minimum) implements ValidationEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
