package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPerformanceObligationAdjustmentNameLengthRule(
        int maxLength) implements ScheduledPerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(ScheduledPerformanceObligationAdjustment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
