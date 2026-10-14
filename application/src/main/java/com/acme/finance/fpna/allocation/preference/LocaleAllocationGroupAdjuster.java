package com.acme.finance.fpna.allocation.preference;

import java.util.Map;

public record LocaleAllocationGroupAdjuster(Map<String, Double> factors) implements AllocationGroupStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(AllocationGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
