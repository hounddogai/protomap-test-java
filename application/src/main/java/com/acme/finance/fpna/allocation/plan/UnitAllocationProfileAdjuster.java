package com.acme.finance.fpna.allocation.plan;

import java.util.Map;

public record UnitAllocationProfileAdjuster(Map<String, Double> factors) implements AllocationProfileModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(AllocationProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
