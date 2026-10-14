package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAdjustmentRequiredLabelRule(
        String message) implements PerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(PerformanceObligationAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
