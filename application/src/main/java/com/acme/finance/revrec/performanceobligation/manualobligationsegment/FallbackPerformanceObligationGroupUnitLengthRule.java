package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationGroupUnitLengthRule(
        int maxLength) implements FallbackPerformanceObligationGroupRule {
    @Override
    public List<String> check(FallbackPerformanceObligationGroup item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
