package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public record RollingPerformanceObligationThresholdLabelLengthRule(
        int maxLength) implements RollingPerformanceObligationThresholdRule {
    @Override
    public List<String> check(RollingPerformanceObligationThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
