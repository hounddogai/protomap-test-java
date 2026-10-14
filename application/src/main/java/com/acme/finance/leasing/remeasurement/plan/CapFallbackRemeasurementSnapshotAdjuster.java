package com.acme.finance.leasing.remeasurement.plan;

public record CapFallbackRemeasurementSnapshotAdjuster(double cap) implements FallbackRemeasurementSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackRemeasurementSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
