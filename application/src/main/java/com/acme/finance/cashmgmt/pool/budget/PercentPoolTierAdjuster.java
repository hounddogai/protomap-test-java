package com.acme.finance.cashmgmt.pool.budget;

public record PercentPoolTierAdjuster(double percent) implements PoolTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
