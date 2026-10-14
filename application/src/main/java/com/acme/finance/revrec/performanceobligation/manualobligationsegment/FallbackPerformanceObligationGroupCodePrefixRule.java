package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackPerformanceObligationGroupCodePrefixRule(
        String prefix) implements FallbackPerformanceObligationGroupRule {
    @Override
    public List<String> check(FallbackPerformanceObligationGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
