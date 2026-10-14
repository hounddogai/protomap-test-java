package com.acme.finance.revrec.schedule.summary;

import java.util.Map;

public record CategoryScheduleMetricAdjuster(Map<String, Double> factors) implements ScheduleMetricFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ScheduleMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
