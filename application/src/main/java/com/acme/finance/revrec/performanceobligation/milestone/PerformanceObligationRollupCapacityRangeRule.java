package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationRollupCapacityRangeRule(
        int min,
        int max) implements PerformanceObligationRollupRule {
    @Override
    public List<String> check(PerformanceObligationRollup item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
