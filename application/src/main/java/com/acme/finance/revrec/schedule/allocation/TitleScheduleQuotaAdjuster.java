package com.acme.finance.revrec.schedule.allocation;

import java.util.Map;

public record TitleScheduleQuotaAdjuster(Map<String, Double> factors) implements ScheduleQuotaFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduleQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
