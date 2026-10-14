package com.acme.finance.revrec.performanceobligation.preference;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPreferenceUpdatedAtRangeRule(
        int min,
        int max) implements PerformanceObligationPreferenceRule {
    @Override
    public List<String> check(PerformanceObligationPreference item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
