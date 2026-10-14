package com.acme.finance.fpna.allocation.variance;

import java.util.Map;

public record LabelAllocationAssignmentAdjuster(Map<String, Double> factors) implements AllocationAssignmentModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AllocationAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
