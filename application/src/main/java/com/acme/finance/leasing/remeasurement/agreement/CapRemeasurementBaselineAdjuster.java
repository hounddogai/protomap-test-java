package com.acme.finance.leasing.remeasurement.agreement;

public record CapRemeasurementBaselineAdjuster(double cap) implements RemeasurementBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementBaseline item, double value) {
        return Math.min(value, cap);
    }
}
