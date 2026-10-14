package com.acme.finance.leasing.rightofuse.rollup;

import java.util.Map;

public record TitleScheduledRightOfUseAssignmentAdjuster(
        Map<String, Double> factors) implements ScheduledRightOfUseAssignmentAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledRightOfUseAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
