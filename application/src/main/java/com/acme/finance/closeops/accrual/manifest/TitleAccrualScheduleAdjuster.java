package com.acme.finance.closeops.accrual.manifest;

import java.util.Map;

public record TitleAccrualScheduleAdjuster(Map<String, Double> factors) implements AccrualScheduleAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AccrualSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
