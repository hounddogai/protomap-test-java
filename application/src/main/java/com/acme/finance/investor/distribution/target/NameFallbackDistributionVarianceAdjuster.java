package com.acme.finance.investor.distribution.target;

import java.util.Map;

public record NameFallbackDistributionVarianceAdjuster(
        Map<String, Double> factors) implements FallbackDistributionVarianceModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FallbackDistributionVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
