package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationBudgetRequiredLocaleRule(String message) implements PerformanceObligationBudgetRule {
    @Override
    public List<String> check(PerformanceObligationBudget item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
