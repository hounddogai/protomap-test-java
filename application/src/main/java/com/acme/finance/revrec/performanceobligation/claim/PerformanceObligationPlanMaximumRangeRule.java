package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPlanMaximumRangeRule(
        double min,
        double max) implements PerformanceObligationPlanRule {
    @Override
    public List<String> check(PerformanceObligationPlan item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
