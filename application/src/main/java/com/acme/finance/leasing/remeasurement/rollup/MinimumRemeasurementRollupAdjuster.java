package com.acme.finance.leasing.remeasurement.rollup;

public record MinimumRemeasurementRollupAdjuster(double minimum) implements RemeasurementRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
