package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record DefaultPerformanceObligationMappingRequiredCategoryRule(
        String message) implements DefaultPerformanceObligationMappingRule {
    @Override
    public List<String> check(DefaultPerformanceObligationMapping item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
