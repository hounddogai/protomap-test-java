package com.acme.finance.credit.covenant.rollup;

import java.util.List;

public record TieredCovenantRollupAdjuster(List<Double> bounds, List<Double> rates) implements CovenantRollupStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CovenantRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
