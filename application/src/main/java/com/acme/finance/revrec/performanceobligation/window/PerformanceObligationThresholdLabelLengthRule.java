package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationThresholdLabelLengthRule(
        int maxLength) implements PerformanceObligationThresholdRule {
    @Override
    public List<String> check(PerformanceObligationThreshold item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
