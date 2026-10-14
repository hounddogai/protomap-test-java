package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationGroupQuantityRangeRule(
        int min,
        int max) implements FallbackPerformanceObligationGroupRule {
    @Override
    public List<String> check(FallbackPerformanceObligationGroup item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
