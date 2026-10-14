package com.acme.finance.cashmgmt.pool.rollup;

import java.util.List;

public record TieredPoolThresholdAdjuster(List<Double> bounds, List<Double> rates) implements PoolThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
