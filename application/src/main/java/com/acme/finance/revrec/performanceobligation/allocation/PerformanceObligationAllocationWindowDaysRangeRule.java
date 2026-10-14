package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAllocationWindowDaysRangeRule(
        int min,
        int max) implements PerformanceObligationAllocationRule {
    @Override
    public List<String> check(PerformanceObligationAllocation item) {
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
