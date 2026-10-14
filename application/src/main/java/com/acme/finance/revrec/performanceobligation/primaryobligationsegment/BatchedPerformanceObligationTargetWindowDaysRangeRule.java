package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationTargetWindowDaysRangeRule(
        int min,
        int max) implements BatchedPerformanceObligationTargetRule {
    @Override
    public List<String> check(BatchedPerformanceObligationTarget item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
