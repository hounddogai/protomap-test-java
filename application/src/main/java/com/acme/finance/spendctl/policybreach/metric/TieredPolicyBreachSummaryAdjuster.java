package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;

public record TieredPolicyBreachSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PolicyBreachSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
