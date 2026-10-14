package com.acme.finance.leasing.remeasurement.mapping;

public record MinimumRemeasurementCheckpointAdjuster(double minimum) implements RemeasurementCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
