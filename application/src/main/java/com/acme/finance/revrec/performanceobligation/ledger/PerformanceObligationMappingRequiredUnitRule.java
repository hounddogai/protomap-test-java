package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationMappingRequiredUnitRule(String message) implements PerformanceObligationMappingRule {
    @Override
    public List<String> check(PerformanceObligationMapping item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
