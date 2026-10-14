package com.acme.finance.investor.commitment.snapshot;

import java.util.Map;

public record LabelGlobalCommitmentSnapshotAdjuster(
        Map<String, Double> factors) implements GlobalCommitmentSnapshotFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(GlobalCommitmentSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
