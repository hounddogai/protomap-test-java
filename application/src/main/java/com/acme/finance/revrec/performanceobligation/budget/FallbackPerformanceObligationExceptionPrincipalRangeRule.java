package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationExceptionPrincipalRangeRule(
        double min,
        double max) implements FallbackPerformanceObligationExceptionRule {
    @Override
    public List<String> check(FallbackPerformanceObligationException item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
