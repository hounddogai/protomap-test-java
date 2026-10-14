package com.acme.finance.leasing.lease.leasepreference;

public record MinimumLeasePolicyAdjuster(double minimum) implements LeasePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeasePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
