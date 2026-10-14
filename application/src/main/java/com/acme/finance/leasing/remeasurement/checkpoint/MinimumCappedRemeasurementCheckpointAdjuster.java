package com.acme.finance.leasing.remeasurement.checkpoint;

public record MinimumCappedRemeasurementCheckpointAdjuster(
        double minimum) implements CappedRemeasurementCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedRemeasurementCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
