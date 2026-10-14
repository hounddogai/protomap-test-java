package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.Map;

public record CountryScheduleMappingAdjuster(Map<String, Double> factors) implements ScheduleMappingStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScheduleMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
