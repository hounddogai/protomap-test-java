package com.acme.finance.revrec.schedule.claim;

import java.util.Map;

public record TitleScheduleClaimAdjuster(Map<String, Double> factors) implements ScheduleClaimStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduleClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
