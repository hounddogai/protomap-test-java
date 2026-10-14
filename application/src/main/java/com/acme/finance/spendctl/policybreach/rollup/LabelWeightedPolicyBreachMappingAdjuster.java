package com.acme.finance.spendctl.policybreach.rollup;

import java.util.Map;

public record LabelWeightedPolicyBreachMappingAdjuster(
        Map<String, Double> factors) implements WeightedPolicyBreachMappingFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WeightedPolicyBreachMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
