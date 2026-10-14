package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAllocationCostRangeRule(
        double min,
        double max) implements PerformanceObligationAllocationRule {
    @Override
    public List<String> check(PerformanceObligationAllocation item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
