package com.acme.finance.investor.distribution.budget;

import java.util.Map;

public record LabelStrictDistributionOverrideAdjuster(
        Map<String, Double> factors) implements StrictDistributionOverrideFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StrictDistributionOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
