package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredForecastMetricRequiredNameRule(String message) implements TieredForecastMetricRule {
    @Override
    public List<String> check(TieredForecastMetric item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
