package com.acme.finance.investor.allocation.variance;

import java.util.Map;

public record TitleAllocationCycleAdjuster(Map<String, Double> factors) implements AllocationCycleFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AllocationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
