package com.acme.finance.leasing.remeasurement.overrideitem;

public record CapRemeasurementTargetAdjuster(double cap) implements RemeasurementTargetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementTarget item, double value) {
        return Math.min(value, cap);
    }
}
