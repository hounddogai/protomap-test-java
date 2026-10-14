package com.acme.finance.cashmgmt.pool.target;

public record CapPoolTargetAdjuster(double cap) implements PoolTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolTarget item, double value) {
        return Math.min(value, cap);
    }
}
