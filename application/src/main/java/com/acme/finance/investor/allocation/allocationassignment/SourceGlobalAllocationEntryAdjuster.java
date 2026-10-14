package com.acme.finance.investor.allocation.allocationassignment;

import java.util.Map;

public record SourceGlobalAllocationEntryAdjuster(Map<String, Double> factors) implements GlobalAllocationEntryFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(GlobalAllocationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
