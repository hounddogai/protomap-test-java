package com.acme.finance.leasing.remeasurement.overrideitem;

public record CapManualRemeasurementPolicyAdjuster(double cap) implements ManualRemeasurementPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualRemeasurementPolicy item, double value) {
        return Math.min(value, cap);
    }
}
