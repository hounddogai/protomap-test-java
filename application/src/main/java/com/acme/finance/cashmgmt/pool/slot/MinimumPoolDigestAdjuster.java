package com.acme.finance.cashmgmt.pool.slot;

public record MinimumPoolDigestAdjuster(double minimum) implements PoolDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
