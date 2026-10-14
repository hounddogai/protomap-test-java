package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationSnapshotGraceDaysRangeRule(
        int min,
        int max) implements PerformanceObligationSnapshotRule {
    @Override
    public List<String> check(PerformanceObligationSnapshot item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
