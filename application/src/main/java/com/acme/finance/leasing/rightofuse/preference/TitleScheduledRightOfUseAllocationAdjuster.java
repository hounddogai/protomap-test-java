package com.acme.finance.leasing.rightofuse.preference;

import java.util.Map;

public record TitleScheduledRightOfUseAllocationAdjuster(
        Map<String, Double> factors) implements ScheduledRightOfUseAllocationStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledRightOfUseAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
