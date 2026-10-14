package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.Map;

public record TitleCappedScheduleQuotaAdjuster(Map<String, Double> factors) implements CappedScheduleQuotaAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CappedScheduleQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
