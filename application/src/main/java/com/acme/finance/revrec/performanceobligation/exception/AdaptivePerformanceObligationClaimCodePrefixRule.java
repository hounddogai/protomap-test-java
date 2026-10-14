package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptivePerformanceObligationClaimCodePrefixRule(
        String prefix) implements AdaptivePerformanceObligationClaimRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
