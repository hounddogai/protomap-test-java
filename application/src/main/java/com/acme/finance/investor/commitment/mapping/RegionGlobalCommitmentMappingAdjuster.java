package com.acme.finance.investor.commitment.mapping;

import java.util.Map;

public record RegionGlobalCommitmentMappingAdjuster(
        Map<String, Double> factors) implements GlobalCommitmentMappingStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(GlobalCommitmentMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
