package com.acme.finance.closeops.elimination.estimate;

import java.util.Map;

public record NameEliminationEstimateAdjuster(Map<String, Double> factors) implements EliminationEstimateStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(EliminationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
