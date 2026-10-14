package com.acme.finance.cashmgmt.pool.slot;

public record CapPoolDigestAdjuster(double cap) implements PoolDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolDigest item, double value) {
        return Math.min(value, cap);
    }
}
