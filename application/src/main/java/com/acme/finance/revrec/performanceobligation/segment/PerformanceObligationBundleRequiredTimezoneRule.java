package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationBundleRequiredTimezoneRule(
        String message) implements PerformanceObligationBundleRule {
    @Override
    public List<String> check(PerformanceObligationBundle item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
