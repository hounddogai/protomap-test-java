package com.acme.finance.cashmgmt.pool.rollup;

public record MinimumPoolPreferenceAdjuster(double minimum) implements PoolPreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
