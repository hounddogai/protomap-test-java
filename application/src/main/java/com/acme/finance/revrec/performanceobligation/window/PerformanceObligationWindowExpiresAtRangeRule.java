package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationWindowExpiresAtRangeRule(
        int min,
        int max) implements PerformanceObligationWindowRule {
    @Override
    public List<String> check(PerformanceObligationWindow item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
