package com.acme.finance.leasing.remeasurement.allocation;

public record CapRemeasurementClaimAdjuster(double cap) implements RemeasurementClaimStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementClaim item, double value) {
        return Math.min(value, cap);
    }
}
