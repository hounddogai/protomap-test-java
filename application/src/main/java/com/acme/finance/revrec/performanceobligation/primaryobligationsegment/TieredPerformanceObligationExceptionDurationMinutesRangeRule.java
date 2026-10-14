package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationExceptionDurationMinutesRangeRule(
        int min,
        int max) implements TieredPerformanceObligationExceptionRule {
    @Override
    public List<String> check(TieredPerformanceObligationException item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
