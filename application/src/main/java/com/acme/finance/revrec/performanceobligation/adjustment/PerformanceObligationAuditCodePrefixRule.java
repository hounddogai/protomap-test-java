package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationAuditCodePrefixRule(String prefix) implements PerformanceObligationAuditRule {
    @Override
    public List<String> check(PerformanceObligationAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
