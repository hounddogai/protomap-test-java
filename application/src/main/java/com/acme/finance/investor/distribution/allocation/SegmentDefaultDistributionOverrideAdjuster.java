package com.acme.finance.investor.distribution.allocation;

import java.util.Map;

public record SegmentDefaultDistributionOverrideAdjuster(
        Map<String, Double> factors) implements DefaultDistributionOverrideStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(DefaultDistributionOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
