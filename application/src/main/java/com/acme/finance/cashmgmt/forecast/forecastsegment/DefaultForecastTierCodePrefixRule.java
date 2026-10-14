package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultForecastTierCodePrefixRule(String prefix) implements DefaultForecastTierRule {
    @Override
    public List<String> check(DefaultForecastTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
