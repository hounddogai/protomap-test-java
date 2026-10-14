package com.acme.finance.fpna.allocation.plan;

import java.util.Map;

public record LabelAllocationPolicyAdjuster(Map<String, Double> factors) implements AllocationPolicyAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AllocationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
