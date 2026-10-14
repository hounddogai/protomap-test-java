package com.acme.finance.cashmgmt.pool.rollup;

public record MinimumPoolThresholdAdjuster(double minimum) implements PoolThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
