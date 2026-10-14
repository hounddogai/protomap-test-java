package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationTargetRequiredLabelRule(
        String message) implements BatchedPerformanceObligationTargetRule {
    @Override
    public List<String> check(BatchedPerformanceObligationTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
