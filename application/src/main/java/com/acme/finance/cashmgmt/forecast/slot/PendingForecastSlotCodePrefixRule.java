package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingForecastSlotCodePrefixRule(String prefix) implements PendingForecastSlotRule {
    @Override
    public List<String> check(PendingForecastSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
