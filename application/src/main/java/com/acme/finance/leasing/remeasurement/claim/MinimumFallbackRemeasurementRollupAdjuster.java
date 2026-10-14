package com.acme.finance.leasing.remeasurement.claim;

public record MinimumFallbackRemeasurementRollupAdjuster(double minimum) implements FallbackRemeasurementRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackRemeasurementRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
