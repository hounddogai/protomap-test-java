package com.acme.finance.leasing.remeasurement.rule;

public record CapRemeasurementDigestAdjuster(double cap) implements RemeasurementDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementDigest item, double value) {
        return Math.min(value, cap);
    }
}
