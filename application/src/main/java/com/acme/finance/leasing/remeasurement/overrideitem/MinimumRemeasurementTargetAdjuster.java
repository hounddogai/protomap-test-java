package com.acme.finance.leasing.remeasurement.overrideitem;

public record MinimumRemeasurementTargetAdjuster(double minimum) implements RemeasurementTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
