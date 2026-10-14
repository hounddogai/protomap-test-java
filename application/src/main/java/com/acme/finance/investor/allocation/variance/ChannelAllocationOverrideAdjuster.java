package com.acme.finance.investor.allocation.variance;

import java.util.Map;

public record ChannelAllocationOverrideAdjuster(Map<String, Double> factors) implements AllocationOverrideAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(AllocationOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
