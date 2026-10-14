package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingPerformanceObligationBudgetCodePrefixRule(
        String prefix) implements RollingPerformanceObligationBudgetRule {
    @Override
    public List<String> check(RollingPerformanceObligationBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
