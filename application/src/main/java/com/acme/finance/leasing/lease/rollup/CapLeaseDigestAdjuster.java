package com.acme.finance.leasing.lease.rollup;

public record CapLeaseDigestAdjuster(double cap) implements LeaseDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseDigest item, double value) {
        return Math.min(value, cap);
    }
}
