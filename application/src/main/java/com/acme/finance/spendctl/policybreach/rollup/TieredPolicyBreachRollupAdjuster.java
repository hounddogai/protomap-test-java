package com.acme.finance.spendctl.policybreach.rollup;

import java.util.List;

public record TieredPolicyBreachRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PolicyBreachRollupStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PolicyBreachRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
