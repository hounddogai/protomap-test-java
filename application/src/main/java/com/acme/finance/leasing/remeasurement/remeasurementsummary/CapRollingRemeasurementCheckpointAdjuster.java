package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record CapRollingRemeasurementCheckpointAdjuster(double cap) implements RollingRemeasurementCheckpointFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingRemeasurementCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
