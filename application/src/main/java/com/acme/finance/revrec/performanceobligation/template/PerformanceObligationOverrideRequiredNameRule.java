package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationOverrideRequiredNameRule(
        String message) implements PerformanceObligationOverrideRule {
    @Override
    public List<String> check(PerformanceObligationOverride item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
