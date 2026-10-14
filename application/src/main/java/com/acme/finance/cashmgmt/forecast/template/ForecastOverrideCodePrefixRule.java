package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ForecastOverrideCodePrefixRule(String prefix) implements ForecastOverrideRule {
    @Override
    public List<String> check(ForecastOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
