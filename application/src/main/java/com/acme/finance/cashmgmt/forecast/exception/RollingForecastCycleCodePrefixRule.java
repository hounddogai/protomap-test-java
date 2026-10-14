package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingForecastCycleCodePrefixRule(String prefix) implements RollingForecastCycleRule {
    @Override
    public List<String> check(RollingForecastCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
