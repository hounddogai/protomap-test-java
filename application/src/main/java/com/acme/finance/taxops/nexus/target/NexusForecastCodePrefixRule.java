package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusForecastCodePrefixRule(String prefix) implements NexusForecastRule {
    @Override
    public List<String> check(NexusForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
