package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPerformanceObligationAdjustmentRequiredCategoryRule(
        String message) implements ScheduledPerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(ScheduledPerformanceObligationAdjustment item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
