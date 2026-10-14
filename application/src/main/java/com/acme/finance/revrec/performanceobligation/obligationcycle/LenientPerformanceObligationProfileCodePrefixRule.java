package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientPerformanceObligationProfileCodePrefixRule(
        String prefix) implements LenientPerformanceObligationProfileRule {
    @Override
    public List<String> check(LenientPerformanceObligationProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
