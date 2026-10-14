package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationOverrideMarginRangeRule(
        double min,
        double max) implements PerformanceObligationOverrideRule {
    @Override
    public List<String> check(PerformanceObligationOverride item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
