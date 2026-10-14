package com.acme.finance.cashmgmt.pool.target;

import java.util.List;

public record TieredPoolTargetAdjuster(List<Double> bounds, List<Double> rates) implements PoolTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
