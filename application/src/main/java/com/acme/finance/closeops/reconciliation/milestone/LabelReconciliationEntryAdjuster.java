package com.acme.finance.closeops.reconciliation.milestone;

import java.util.Map;

public record LabelReconciliationEntryAdjuster(Map<String, Double> factors) implements ReconciliationEntryModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReconciliationEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
