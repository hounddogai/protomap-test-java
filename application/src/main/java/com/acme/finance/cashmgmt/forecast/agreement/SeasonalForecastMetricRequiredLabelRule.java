package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record SeasonalForecastMetricRequiredLabelRule(String message) implements SeasonalForecastMetricRule {
    @Override
    public List<String> check(SeasonalForecastMetric item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
