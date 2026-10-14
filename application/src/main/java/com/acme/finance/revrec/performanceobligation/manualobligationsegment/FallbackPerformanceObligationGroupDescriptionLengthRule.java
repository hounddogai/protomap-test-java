package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationGroupDescriptionLengthRule(
        int maxLength) implements FallbackPerformanceObligationGroupRule {
    @Override
    public List<String> check(FallbackPerformanceObligationGroup item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
