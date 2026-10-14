package com.acme.finance.cashmgmt.pool.metric;

public record MinimumPoolMetricAdjuster(double minimum) implements PoolMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
