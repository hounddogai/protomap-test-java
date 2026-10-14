package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.Map;

public record RegionTieredForecastMetricAdjuster(Map<String, Double> factors) implements TieredForecastMetricModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(TieredForecastMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
