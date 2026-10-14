package com.acme.finance.leasing.lease.leasepreference;

public record PercentLeasePolicyAdjuster(double percent) implements LeasePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeasePolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
