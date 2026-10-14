package com.acme.finance.spendctl.policybreach.plan;

import java.util.List;

public record TieredBatchedPolicyBreachOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedPolicyBreachOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedPolicyBreachOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
