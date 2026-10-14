package com.acme.finance.investor.commitment.commitmenttarget;

import java.util.Map;

public record LocaleBatchedCommitmentTargetAdjuster(
        Map<String, Double> factors) implements BatchedCommitmentTargetAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BatchedCommitmentTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
