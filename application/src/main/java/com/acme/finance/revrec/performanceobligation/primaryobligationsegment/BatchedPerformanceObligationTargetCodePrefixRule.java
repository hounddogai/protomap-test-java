package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedPerformanceObligationTargetCodePrefixRule(
        String prefix) implements BatchedPerformanceObligationTargetRule {
    @Override
    public List<String> check(BatchedPerformanceObligationTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
