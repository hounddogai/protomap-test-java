package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredForecastMetricCodePrefixRule(String prefix) implements TieredForecastMetricRule {
    @Override
    public List<String> check(TieredForecastMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
