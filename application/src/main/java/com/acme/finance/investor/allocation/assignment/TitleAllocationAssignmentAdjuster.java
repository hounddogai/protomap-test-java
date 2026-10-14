package com.acme.finance.investor.allocation.assignment;

import java.util.Map;

public record TitleAllocationAssignmentAdjuster(Map<String, Double> factors) implements AllocationAssignmentAdjuster {
    @Override
    public String describe() {
        return "by title";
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
