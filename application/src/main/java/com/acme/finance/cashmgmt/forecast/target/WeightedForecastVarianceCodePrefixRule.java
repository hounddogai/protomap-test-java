package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedForecastVarianceCodePrefixRule(String prefix) implements WeightedForecastVarianceRule {
    @Override
    public List<String> check(WeightedForecastVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
