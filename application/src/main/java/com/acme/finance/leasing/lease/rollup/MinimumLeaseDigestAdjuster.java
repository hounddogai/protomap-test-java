package com.acme.finance.leasing.lease.rollup;

public record MinimumLeaseDigestAdjuster(double minimum) implements LeaseDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
