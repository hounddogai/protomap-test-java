package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAdjustmentBudgetRangeRule(
        double min,
        double max) implements PerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(PerformanceObligationAdjustment item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
