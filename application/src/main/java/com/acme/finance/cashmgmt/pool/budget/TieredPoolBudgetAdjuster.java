package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;

public record TieredPoolBudgetAdjuster(List<Double> bounds, List<Double> rates) implements PoolBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
