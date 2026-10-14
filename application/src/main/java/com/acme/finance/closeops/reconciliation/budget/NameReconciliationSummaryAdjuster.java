package com.acme.finance.closeops.reconciliation.budget;

import java.util.Map;

public record NameReconciliationSummaryAdjuster(Map<String, Double> factors) implements ReconciliationSummaryModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ReconciliationSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
