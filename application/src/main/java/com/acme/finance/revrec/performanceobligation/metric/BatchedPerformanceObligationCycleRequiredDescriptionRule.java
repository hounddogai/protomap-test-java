package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationCycleRequiredDescriptionRule(
        String message) implements BatchedPerformanceObligationCycleRule {
    @Override
    public List<String> check(BatchedPerformanceObligationCycle item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
