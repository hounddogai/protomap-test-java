package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.Map;

public record TitleWeightedPeriodCloseEstimateAdjuster(
        Map<String, Double> factors) implements WeightedPeriodCloseEstimateStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedPeriodCloseEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
