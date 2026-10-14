package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictPerformanceObligationPlanAmountRangeRule(
        double min,
        double max) implements StrictPerformanceObligationPlanRule {
    @Override
    public List<String> check(StrictPerformanceObligationPlan item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
