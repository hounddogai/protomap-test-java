package com.acme.finance.cashmgmt.forecast.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedForecastExceptionCodePrefixRule(String prefix) implements BatchedForecastExceptionRule {
    @Override
    public List<String> check(BatchedForecastException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
