package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record DefaultPerformanceObligationExceptionAmountRangeRule(
        double min,
        double max) implements DefaultPerformanceObligationExceptionRule {
    @Override
    public List<String> check(DefaultPerformanceObligationException item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
