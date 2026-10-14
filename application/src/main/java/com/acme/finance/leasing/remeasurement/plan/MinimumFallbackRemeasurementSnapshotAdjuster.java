package com.acme.finance.leasing.remeasurement.plan;

public record MinimumFallbackRemeasurementSnapshotAdjuster(
        double minimum) implements FallbackRemeasurementSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackRemeasurementSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
