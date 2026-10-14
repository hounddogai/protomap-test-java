package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record RollingPerformanceObligationBudgetMinimumRangeRule(
        double min,
        double max) implements RollingPerformanceObligationBudgetRule {
    @Override
    public List<String> check(RollingPerformanceObligationBudget item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
