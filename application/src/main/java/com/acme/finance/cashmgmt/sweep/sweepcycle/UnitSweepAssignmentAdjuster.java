package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.Map;

public record UnitSweepAssignmentAdjuster(Map<String, Double> factors) implements SweepAssignmentAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(SweepAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
