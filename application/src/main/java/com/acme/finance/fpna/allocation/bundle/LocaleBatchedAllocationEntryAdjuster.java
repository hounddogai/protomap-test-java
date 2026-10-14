package com.acme.finance.fpna.allocation.bundle;

import java.util.Map;

public record LocaleBatchedAllocationEntryAdjuster(
        Map<String, Double> factors) implements BatchedAllocationEntryModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BatchedAllocationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
