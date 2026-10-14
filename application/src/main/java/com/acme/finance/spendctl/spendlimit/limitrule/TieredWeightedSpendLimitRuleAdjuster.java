package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;

public record TieredWeightedSpendLimitRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedSpendLimitRuleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedSpendLimitRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
