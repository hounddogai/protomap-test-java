package com.acme.finance.leasing.remeasurement.mapping;

public record PercentRemeasurementCheckpointAdjuster(double percent) implements RemeasurementCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
