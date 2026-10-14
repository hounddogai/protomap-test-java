package com.acme.finance.spendctl.policybreach.assignment;

import java.util.Map;

public record TitleWeightedPolicyBreachSummaryAdjuster(
        Map<String, Double> factors) implements WeightedPolicyBreachSummaryModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedPolicyBreachSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
