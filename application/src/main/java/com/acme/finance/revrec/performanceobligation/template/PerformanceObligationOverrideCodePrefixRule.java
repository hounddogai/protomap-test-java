package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationOverrideCodePrefixRule(String prefix) implements PerformanceObligationOverrideRule {
    @Override
    public List<String> check(PerformanceObligationOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
