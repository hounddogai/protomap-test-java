package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAssignmentValueDateRangeRule(
        int min,
        int max) implements PerformanceObligationAssignmentRule {
    @Override
    public List<String> check(PerformanceObligationAssignment item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
