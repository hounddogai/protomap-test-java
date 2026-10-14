package com.acme.finance.revrec.schedule.variance;

import java.util.Map;

public record SourceScheduleSlotAdjuster(Map<String, Double> factors) implements ScheduleSlotAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ScheduleSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
