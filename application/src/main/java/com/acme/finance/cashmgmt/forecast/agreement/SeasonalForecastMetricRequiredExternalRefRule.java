package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record SeasonalForecastMetricRequiredExternalRefRule(String message) implements SeasonalForecastMetricRule {
    @Override
    public List<String> check(SeasonalForecastMetric item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
