package com.acme.finance.investor.commitment.threshold;

import java.util.List;

public record TieredScheduledCommitmentMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledCommitmentMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledCommitmentMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
