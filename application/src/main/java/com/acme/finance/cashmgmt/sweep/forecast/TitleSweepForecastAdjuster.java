package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.Map;

public record TitleSweepForecastAdjuster(Map<String, Double> factors) implements SweepForecastAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SweepForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
