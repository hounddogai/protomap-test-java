package com.acme.finance.leasing.remeasurement.summary;

public record MinimumRemeasurementCycleAdjuster(double minimum) implements RemeasurementCycleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
