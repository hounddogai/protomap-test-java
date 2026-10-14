package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationCycleRequiredCodeRule(
        String message) implements FallbackPerformanceObligationCycleRule {
    @Override
    public List<String> check(FallbackPerformanceObligationCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
