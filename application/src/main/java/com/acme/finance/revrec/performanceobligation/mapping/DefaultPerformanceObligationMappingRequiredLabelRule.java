package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record DefaultPerformanceObligationMappingRequiredLabelRule(
        String message) implements DefaultPerformanceObligationMappingRule {
    @Override
    public List<String> check(DefaultPerformanceObligationMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
