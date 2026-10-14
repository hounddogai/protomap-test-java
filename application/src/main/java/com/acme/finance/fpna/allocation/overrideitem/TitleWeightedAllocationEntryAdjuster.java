package com.acme.finance.fpna.allocation.overrideitem;

import java.util.Map;

public record TitleWeightedAllocationEntryAdjuster(Map<String, Double> factors) implements WeightedAllocationEntryStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedAllocationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
