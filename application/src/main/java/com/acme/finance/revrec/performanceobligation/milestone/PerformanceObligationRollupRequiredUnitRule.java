package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationRollupRequiredUnitRule(String message) implements PerformanceObligationRollupRule {
    @Override
    public List<String> check(PerformanceObligationRollup item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
