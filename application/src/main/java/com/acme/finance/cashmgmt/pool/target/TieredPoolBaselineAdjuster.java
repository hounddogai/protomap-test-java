package com.acme.finance.cashmgmt.pool.target;

import java.util.List;

public record TieredPoolBaselineAdjuster(List<Double> bounds, List<Double> rates) implements PoolBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
