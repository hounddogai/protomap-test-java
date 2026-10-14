package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationAssignmentCodePrefixRule(
        String prefix) implements PerformanceObligationAssignmentRule {
    @Override
    public List<String> check(PerformanceObligationAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
