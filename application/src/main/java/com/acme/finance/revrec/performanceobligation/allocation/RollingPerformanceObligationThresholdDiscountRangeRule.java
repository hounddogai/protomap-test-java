package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public record RollingPerformanceObligationThresholdDiscountRangeRule(
        double min,
        double max) implements RollingPerformanceObligationThresholdRule {
    @Override
    public List<String> check(RollingPerformanceObligationThreshold item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
