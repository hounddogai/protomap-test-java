package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolMetricAdjuster(double step) implements PoolMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
