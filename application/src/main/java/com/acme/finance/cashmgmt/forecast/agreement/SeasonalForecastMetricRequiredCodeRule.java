package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record SeasonalForecastMetricRequiredCodeRule(String message) implements SeasonalForecastMetricRule {
    @Override
    public List<String> check(SeasonalForecastMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
