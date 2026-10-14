package com.acme.finance.fpna.allocation.estimate;

import java.util.Map;

public record LocaleAllocationSnapshotAdjuster(Map<String, Double> factors) implements AllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(AllocationSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
