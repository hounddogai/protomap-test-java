package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public record RollingPerformanceObligationThresholdRequiredCodeRule(
        String message) implements RollingPerformanceObligationThresholdRule {
    @Override
    public List<String> check(RollingPerformanceObligationThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
