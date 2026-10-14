package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPlanMarginRangeRule(
        double min,
        double max) implements PerformanceObligationPlanRule {
    @Override
    public List<String> check(PerformanceObligationPlan item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
