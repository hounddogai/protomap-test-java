package com.acme.finance.fpna.allocation.agreement;

import java.util.Map;

public record TitleAllocationEntryAdjuster(Map<String, Double> factors) implements AllocationEntryStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
