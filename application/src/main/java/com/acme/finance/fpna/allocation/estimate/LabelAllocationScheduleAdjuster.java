package com.acme.finance.fpna.allocation.estimate;

import java.util.Map;

public record LabelAllocationScheduleAdjuster(Map<String, Double> factors) implements AllocationScheduleFactor {
    @Override
    public String describe() {
        return "by label";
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
