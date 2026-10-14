package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationAllocationCodePrefixRule(
        String prefix) implements PerformanceObligationAllocationRule {
    @Override
    public List<String> check(PerformanceObligationAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
