package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record RollingRemeasurementCheckpointMaximumOffsetAdjuster(
        double weight) implements RollingRemeasurementCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(RollingRemeasurementCheckpoint item, double value) {
        return value + item.getMaximum() * weight;
    }
}
