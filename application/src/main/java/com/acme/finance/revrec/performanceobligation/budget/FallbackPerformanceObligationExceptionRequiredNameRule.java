package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationExceptionRequiredNameRule(
        String message) implements FallbackPerformanceObligationExceptionRule {
    @Override
    public List<String> check(FallbackPerformanceObligationException item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
