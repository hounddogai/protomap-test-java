package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;

public record TieredPrimarySweepRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimarySweepRuleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimarySweepRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
