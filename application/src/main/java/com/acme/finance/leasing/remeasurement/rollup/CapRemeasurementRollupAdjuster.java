package com.acme.finance.leasing.remeasurement.rollup;

public record CapRemeasurementRollupAdjuster(double cap) implements RemeasurementRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementRollup item, double value) {
        return Math.min(value, cap);
    }
}
