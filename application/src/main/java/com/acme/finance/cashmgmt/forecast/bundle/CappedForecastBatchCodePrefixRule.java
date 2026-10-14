package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedForecastBatchCodePrefixRule(String prefix) implements CappedForecastBatchRule {
    @Override
    public List<String> check(CappedForecastBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
