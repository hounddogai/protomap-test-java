package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredForecastMetricFloorValueRangeRule(double min, double max) implements TieredForecastMetricRule {
    @Override
    public List<String> check(TieredForecastMetric item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
