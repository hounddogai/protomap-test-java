package com.acme.finance.closeops.elimination.draft;

import java.util.Map;

public record NameBatchedEliminationVarianceAdjuster(
        Map<String, Double> factors) implements BatchedEliminationVarianceStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedEliminationVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
