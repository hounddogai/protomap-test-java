package com.acme.finance.regreport.validation.reservation;

public record MinimumValidationSnapshotAdjuster(double minimum) implements ValidationSnapshotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
