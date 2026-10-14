package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictForecastDraftCodePrefixRule(String prefix) implements StrictForecastDraftRule {
    @Override
    public List<String> check(StrictForecastDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
