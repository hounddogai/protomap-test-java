package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalCovenantPreferenceCodePrefixRule(String prefix) implements SeasonalCovenantPreferenceRule {
    @Override
    public List<String> check(SeasonalCovenantPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
