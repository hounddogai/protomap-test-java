package com.acme.finance.investor.allocation.claim;

import java.util.Map;

public record NameAllocationRollupAdjuster(Map<String, Double> factors) implements AllocationRollupFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AllocationRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
