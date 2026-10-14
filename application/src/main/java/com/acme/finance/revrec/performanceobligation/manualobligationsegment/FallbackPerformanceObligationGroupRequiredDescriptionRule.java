package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationGroupRequiredDescriptionRule(
        String message) implements FallbackPerformanceObligationGroupRule {
    @Override
    public List<String> check(FallbackPerformanceObligationGroup item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
