package com.acme.finance.revrec.performanceobligation.preference;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPreferenceRequiredCodeRule(
        String message) implements PerformanceObligationPreferenceRule {
    @Override
    public List<String> check(PerformanceObligationPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
