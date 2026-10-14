package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualPerformanceObligationEntryCodePrefixRule(
        String prefix) implements ManualPerformanceObligationEntryRule {
    @Override
    public List<String> check(ManualPerformanceObligationEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
