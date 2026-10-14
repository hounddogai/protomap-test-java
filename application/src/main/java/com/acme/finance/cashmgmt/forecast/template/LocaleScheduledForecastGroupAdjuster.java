package com.acme.finance.cashmgmt.forecast.template;

import java.util.Map;

public record LocaleScheduledForecastGroupAdjuster(Map<String, Double> factors) implements ScheduledForecastGroupStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ScheduledForecastGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
