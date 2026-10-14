package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalNavMappingCodePrefixRule(String prefix) implements SeasonalNavMappingRule {
    @Override
    public List<String> check(SeasonalNavMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
