package com.acme.finance.leasing.remeasurement.adjustment;

public record MinimumRemeasurementAdjustmentAdjuster(double minimum) implements RemeasurementAdjustmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
