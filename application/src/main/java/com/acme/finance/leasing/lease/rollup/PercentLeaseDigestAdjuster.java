package com.acme.finance.leasing.lease.rollup;

public record PercentLeaseDigestAdjuster(double percent) implements LeaseDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
