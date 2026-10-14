package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record DefaultPerformanceObligationExceptionRequiredTitleRule(
        String message) implements DefaultPerformanceObligationExceptionRule {
    @Override
    public List<String> check(DefaultPerformanceObligationException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
