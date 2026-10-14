package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationMetricWindowDaysRangeRule(
        int min,
        int max) implements PerformanceObligationMetricRule {
    @Override
    public List<String> check(PerformanceObligationMetric item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
