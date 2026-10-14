package com.acme.finance.cashmgmt.pool.rollup;

public record MinimumPoolRollupAdjuster(double minimum) implements PoolRollupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
