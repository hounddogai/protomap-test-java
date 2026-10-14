package com.acme.finance.cashmgmt.pool.budget;

public record MinimumPoolOverrideAdjuster(double minimum) implements PoolOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
