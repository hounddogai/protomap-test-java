package com.acme.finance.revrec.schedule.group;

import java.util.Map;

public record SourceScheduleBundleAdjuster(Map<String, Double> factors) implements ScheduleBundleAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ScheduleBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
