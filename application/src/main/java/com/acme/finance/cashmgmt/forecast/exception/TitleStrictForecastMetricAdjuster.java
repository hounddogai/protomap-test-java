package com.acme.finance.cashmgmt.forecast.exception;

import java.util.Map;

public record TitleStrictForecastMetricAdjuster(Map<String, Double> factors) implements StrictForecastMetricModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StrictForecastMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
