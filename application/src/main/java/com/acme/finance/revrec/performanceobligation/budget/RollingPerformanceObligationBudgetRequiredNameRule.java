package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record RollingPerformanceObligationBudgetRequiredNameRule(
        String message) implements RollingPerformanceObligationBudgetRule {
    @Override
    public List<String> check(RollingPerformanceObligationBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
