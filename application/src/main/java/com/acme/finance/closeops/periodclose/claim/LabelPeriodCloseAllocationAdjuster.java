package com.acme.finance.closeops.periodclose.claim;

import java.util.Map;

public record LabelPeriodCloseAllocationAdjuster(Map<String, Double> factors) implements PeriodCloseAllocationAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PeriodCloseAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
