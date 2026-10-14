package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryForecastItemCodePrefixRule(String prefix) implements PrimaryForecastItemRule {
    @Override
    public List<String> check(PrimaryForecastItem item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
