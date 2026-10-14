package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedForecastBatchCodePrefixRule(String prefix) implements WeightedForecastBatchRule {
    @Override
    public List<String> check(WeightedForecastBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
