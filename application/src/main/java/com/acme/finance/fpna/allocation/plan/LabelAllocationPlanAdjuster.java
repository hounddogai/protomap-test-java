package com.acme.finance.fpna.allocation.plan;

import java.util.Map;

public record LabelAllocationPlanAdjuster(Map<String, Double> factors) implements AllocationPlanModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AllocationPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
