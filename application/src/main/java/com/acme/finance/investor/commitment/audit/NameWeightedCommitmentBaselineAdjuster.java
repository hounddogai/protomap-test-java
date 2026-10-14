package com.acme.finance.investor.commitment.audit;

import java.util.Map;

public record NameWeightedCommitmentBaselineAdjuster(
        Map<String, Double> factors) implements WeightedCommitmentBaselineStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WeightedCommitmentBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
