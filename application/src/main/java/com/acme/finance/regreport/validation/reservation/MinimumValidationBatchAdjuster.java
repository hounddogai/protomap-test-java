package com.acme.finance.regreport.validation.reservation;

public record MinimumValidationBatchAdjuster(double minimum) implements ValidationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
