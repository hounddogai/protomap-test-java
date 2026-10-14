package com.acme.finance.leasing.lease.leasepreference;

public record CapLeasePolicyAdjuster(double cap) implements LeasePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeasePolicy item, double value) {
        return Math.min(value, cap);
    }
}
