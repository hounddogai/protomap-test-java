package com.acme.finance.cashmgmt.pool.budget;

public record CapPoolTierAdjuster(double cap) implements PoolTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolTier item, double value) {
        return Math.min(value, cap);
    }
}
