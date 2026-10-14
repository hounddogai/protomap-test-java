package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationMappingCodePrefixRule(String prefix) implements PerformanceObligationMappingRule {
    @Override
    public List<String> check(PerformanceObligationMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
