package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.Map;

public record LabelCappedAllocationAdjustmentAdjuster(
        Map<String, Double> factors) implements CappedAllocationAdjustmentFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedAllocationAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
