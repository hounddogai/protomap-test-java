package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultPerformanceObligationMappingCodePrefixRule(
        String prefix) implements DefaultPerformanceObligationMappingRule {
    @Override
    public List<String> check(DefaultPerformanceObligationMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
