package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalNexusCycleCodePrefixRule(String prefix) implements SeasonalNexusCycleRule {
    @Override
    public List<String> check(SeasonalNexusCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
