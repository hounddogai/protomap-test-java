package com.acme.finance.investor.allocation.rule;

import java.util.Map;

public record ChannelAllocationScheduleAdjuster(Map<String, Double> factors) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(AllocationSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
