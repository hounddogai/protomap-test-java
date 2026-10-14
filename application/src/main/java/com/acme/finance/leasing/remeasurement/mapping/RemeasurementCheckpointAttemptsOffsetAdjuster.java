package com.acme.finance.leasing.remeasurement.mapping;

public record RemeasurementCheckpointAttemptsOffsetAdjuster(double weight) implements RemeasurementCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(RemeasurementCheckpoint item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
