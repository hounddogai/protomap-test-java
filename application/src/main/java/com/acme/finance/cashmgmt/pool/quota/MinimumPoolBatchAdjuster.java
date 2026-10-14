package com.acme.finance.cashmgmt.pool.quota;

public record MinimumPoolBatchAdjuster(double minimum) implements PoolBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
