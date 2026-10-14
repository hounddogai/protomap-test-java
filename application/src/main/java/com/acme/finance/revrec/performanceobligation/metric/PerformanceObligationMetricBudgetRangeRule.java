package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationMetricBudgetRangeRule(
        double min,
        double max) implements PerformanceObligationMetricRule {
    @Override
    public List<String> check(PerformanceObligationMetric item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
