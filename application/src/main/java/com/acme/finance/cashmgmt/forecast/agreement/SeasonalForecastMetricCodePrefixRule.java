package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalForecastMetricCodePrefixRule(String prefix) implements SeasonalForecastMetricRule {
    @Override
    public List<String> check(SeasonalForecastMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
