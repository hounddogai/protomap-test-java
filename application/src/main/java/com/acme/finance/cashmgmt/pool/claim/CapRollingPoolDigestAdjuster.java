package com.acme.finance.cashmgmt.pool.claim;

public record CapRollingPoolDigestAdjuster(double cap) implements RollingPoolDigestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingPoolDigest item, double value) {
        return Math.min(value, cap);
    }
}
