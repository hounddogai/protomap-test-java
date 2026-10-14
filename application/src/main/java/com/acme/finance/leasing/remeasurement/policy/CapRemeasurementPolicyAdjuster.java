package com.acme.finance.leasing.remeasurement.policy;

public record CapRemeasurementPolicyAdjuster(double cap) implements RemeasurementPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementPolicy item, double value) {
        return Math.min(value, cap);
    }
}
