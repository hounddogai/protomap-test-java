package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ForecastRecordCodePrefixRule(String prefix) implements ForecastRecordRule {
    @Override
    public List<String> check(ForecastRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
