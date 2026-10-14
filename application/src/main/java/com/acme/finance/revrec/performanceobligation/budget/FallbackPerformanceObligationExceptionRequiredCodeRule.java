package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationExceptionRequiredCodeRule(
        String message) implements FallbackPerformanceObligationExceptionRule {
    @Override
    public List<String> check(FallbackPerformanceObligationException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
