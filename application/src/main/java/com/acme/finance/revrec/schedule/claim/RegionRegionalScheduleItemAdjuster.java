package com.acme.finance.revrec.schedule.claim;

import java.util.Map;

public record RegionRegionalScheduleItemAdjuster(Map<String, Double> factors) implements RegionalScheduleItemStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RegionalScheduleItem item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
