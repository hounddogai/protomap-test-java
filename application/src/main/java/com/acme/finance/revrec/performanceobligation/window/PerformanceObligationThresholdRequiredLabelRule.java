package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationThresholdRequiredLabelRule(
        String message) implements PerformanceObligationThresholdRule {
    @Override
    public List<String> check(PerformanceObligationThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
