package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationBudgetTenorDaysRangeRule(
        int min,
        int max) implements PerformanceObligationBudgetRule {
    @Override
    public List<String> check(PerformanceObligationBudget item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
