package com.acme.finance.leasing.remeasurement.agreement;

public record CapRemeasurementProfileAdjuster(double cap) implements RemeasurementProfileStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementProfile item, double value) {
        return Math.min(value, cap);
    }
}
