package com.acme.finance.investor.commitment.assignment;

import java.util.Map;

public record CategoryCommitmentSnapshotAdjuster(Map<String, Double> factors) implements CommitmentSnapshotFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CommitmentSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
