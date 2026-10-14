package com.acme.finance.investor.allocation.allocationassignment;

import java.util.Map;

public record TitleFallbackAllocationAssignmentAdjuster(
        Map<String, Double> factors) implements FallbackAllocationAssignmentFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FallbackAllocationAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
