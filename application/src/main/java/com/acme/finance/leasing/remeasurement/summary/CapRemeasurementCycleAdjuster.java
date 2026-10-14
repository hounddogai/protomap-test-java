package com.acme.finance.leasing.remeasurement.summary;

public record CapRemeasurementCycleAdjuster(double cap) implements RemeasurementCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementCycle item, double value) {
        return Math.min(value, cap);
    }
}
