package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationAdjustmentRequiredSegmentRule(
        String message) implements PerformanceObligationAdjustmentRule {
    @Override
    public List<String> check(PerformanceObligationAdjustment item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
