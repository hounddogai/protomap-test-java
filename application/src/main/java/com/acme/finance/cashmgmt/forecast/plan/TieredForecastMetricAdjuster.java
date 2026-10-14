package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;

public record TieredForecastMetricAdjuster(List<Double> bounds, List<Double> rates) implements ForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ForecastMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
