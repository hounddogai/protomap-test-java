package com.acme.finance.leasing.lease.bundle;

public record CapLeaseBatchAdjuster(double cap) implements LeaseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseBatch item, double value) {
        return Math.min(value, cap);
    }
}
