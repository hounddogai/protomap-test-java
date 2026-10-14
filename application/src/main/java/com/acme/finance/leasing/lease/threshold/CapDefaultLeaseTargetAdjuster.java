package com.acme.finance.leasing.lease.threshold;

public record CapDefaultLeaseTargetAdjuster(double cap) implements DefaultLeaseTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultLeaseTarget item, double value) {
        return Math.min(value, cap);
    }
}
