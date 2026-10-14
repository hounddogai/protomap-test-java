package com.acme.finance.leasing.lease.leaserollup;

public record CapLeaseCycleAdjuster(double cap) implements LeaseCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseCycle item, double value) {
        return Math.min(value, cap);
    }
}
