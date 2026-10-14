package com.acme.finance.cashmgmt.pool.allocation;

public record CapPoolGroupAdjuster(double cap) implements PoolGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolGroup item, double value) {
        return Math.min(value, cap);
    }
}
