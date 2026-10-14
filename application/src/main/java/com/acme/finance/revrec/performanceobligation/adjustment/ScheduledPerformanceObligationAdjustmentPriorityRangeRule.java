package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPerformanceObligationAdjustmentPriorityRangeRule(
        int min,
        int max) implements ScheduledPerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(ScheduledPerformanceObligationAdjustment item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
