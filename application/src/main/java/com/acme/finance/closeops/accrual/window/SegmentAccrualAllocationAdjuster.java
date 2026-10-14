package com.acme.finance.closeops.accrual.window;

import java.util.Map;

public record SegmentAccrualAllocationAdjuster(Map<String, Double> factors) implements AccrualAllocationModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AccrualAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
