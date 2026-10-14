package com.acme.finance.investor.commitment.target;

import java.util.Map;

public record LabelScheduledCommitmentThresholdAdjuster(
        Map<String, Double> factors) implements ScheduledCommitmentThresholdFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledCommitmentThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
