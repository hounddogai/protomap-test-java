package com.acme.finance.cashmgmt.pool.milestone;

import java.util.List;

public record TieredPoolRuleAdjuster(List<Double> bounds, List<Double> rates) implements PoolRuleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
