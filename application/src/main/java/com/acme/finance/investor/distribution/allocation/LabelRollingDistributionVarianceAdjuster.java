package com.acme.finance.investor.distribution.allocation;

import java.util.Map;

public record LabelRollingDistributionVarianceAdjuster(
        Map<String, Double> factors) implements RollingDistributionVarianceModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingDistributionVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
