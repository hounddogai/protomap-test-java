package com.acme.finance.revrec.schedule.threshold;

import java.util.Map;

public record TitleScheduleThresholdAdjuster(Map<String, Double> factors) implements ScheduleThresholdStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduleThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
