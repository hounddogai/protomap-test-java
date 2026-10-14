package com.acme.finance.investor.allocation.entry;

import java.util.Map;

public record ChannelAllocationBaselineAdjuster(Map<String, Double> factors) implements AllocationBaselineModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(AllocationBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
