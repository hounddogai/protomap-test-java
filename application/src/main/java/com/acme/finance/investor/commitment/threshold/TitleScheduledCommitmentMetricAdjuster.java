package com.acme.finance.investor.commitment.threshold;

import java.util.Map;

public record TitleScheduledCommitmentMetricAdjuster(
        Map<String, Double> factors) implements ScheduledCommitmentMetricAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledCommitmentMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
