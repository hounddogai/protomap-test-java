package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.Map;

public record TitleScheduledCommitmentSnapshotAdjuster(
        Map<String, Double> factors) implements ScheduledCommitmentSnapshotStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledCommitmentSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
