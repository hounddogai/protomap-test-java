package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationExceptionRequiredLocaleRule(
        String message) implements TieredPerformanceObligationExceptionRule {
    @Override
    public List<String> check(TieredPerformanceObligationException item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
