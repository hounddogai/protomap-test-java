package com.acme.finance.cashmgmt.pool.rollup;

public record PercentPoolPreferenceAdjuster(double percent) implements PoolPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
