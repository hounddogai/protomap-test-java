package com.acme.finance.investor.distribution.rollup;

import java.util.Map;

public record LabelDistributionProfileAdjuster(Map<String, Double> factors) implements DistributionProfileStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DistributionProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
