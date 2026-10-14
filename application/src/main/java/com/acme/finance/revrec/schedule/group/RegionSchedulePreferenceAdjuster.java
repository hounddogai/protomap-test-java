package com.acme.finance.revrec.schedule.group;

import java.util.Map;

public record RegionSchedulePreferenceAdjuster(Map<String, Double> factors) implements SchedulePreferenceStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(SchedulePreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
