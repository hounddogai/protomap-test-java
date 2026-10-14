package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationCycleCodePrefixRule(String prefix) implements PerformanceObligationCycleRule {
    @Override
    public List<String> check(PerformanceObligationCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
