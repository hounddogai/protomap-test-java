package com.acme.finance.closeops.reconciliation.plan;

import java.util.Map;

public record TitleScheduledReconciliationRequestAdjuster(
        Map<String, Double> factors) implements ScheduledReconciliationRequestFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledReconciliationRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
