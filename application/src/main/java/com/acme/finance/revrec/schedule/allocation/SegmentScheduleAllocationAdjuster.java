package com.acme.finance.revrec.schedule.allocation;

import java.util.Map;

public record SegmentScheduleAllocationAdjuster(Map<String, Double> factors) implements ScheduleAllocationStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ScheduleAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
