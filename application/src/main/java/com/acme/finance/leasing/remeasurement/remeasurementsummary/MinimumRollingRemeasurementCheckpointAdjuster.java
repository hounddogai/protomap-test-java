package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record MinimumRollingRemeasurementCheckpointAdjuster(
        double minimum) implements RollingRemeasurementCheckpointFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingRemeasurementCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
