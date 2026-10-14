package com.acme.finance.cashmgmt.forecast.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ForecastEstimateCodePrefixRule(String prefix) implements ForecastEstimateRule {
    @Override
    public List<String> check(ForecastEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
