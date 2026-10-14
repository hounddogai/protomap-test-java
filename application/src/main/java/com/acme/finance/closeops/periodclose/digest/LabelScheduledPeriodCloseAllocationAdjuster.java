package com.acme.finance.closeops.periodclose.digest;

import java.util.Map;

public record LabelScheduledPeriodCloseAllocationAdjuster(
        Map<String, Double> factors) implements ScheduledPeriodCloseAllocationFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledPeriodCloseAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
