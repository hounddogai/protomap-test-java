package com.acme.finance.cashmgmt.pool.rollup;

public record CapPoolPreferenceAdjuster(double cap) implements PoolPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolPreference item, double value) {
        return Math.min(value, cap);
    }
}
