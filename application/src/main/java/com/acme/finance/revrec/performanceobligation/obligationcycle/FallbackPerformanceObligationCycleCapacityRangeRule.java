package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationCycleCapacityRangeRule(
        int min,
        int max) implements FallbackPerformanceObligationCycleRule {
    @Override
    public List<String> check(FallbackPerformanceObligationCycle item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
