package com.acme.finance.cashmgmt.pool.budget;

import java.util.Map;

public record LabelPoolAssignmentAdjuster(Map<String, Double> factors) implements PoolAssignmentFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PoolAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
