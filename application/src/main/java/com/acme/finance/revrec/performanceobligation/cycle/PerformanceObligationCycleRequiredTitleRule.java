package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationCycleRequiredTitleRule(String message) implements PerformanceObligationCycleRule {
    @Override
    public List<String> check(PerformanceObligationCycle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
