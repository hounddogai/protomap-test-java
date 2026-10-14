package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredForecastMetricRequiredCodeRule(String message) implements TieredForecastMetricRule {
    @Override
    public List<String> check(TieredForecastMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
