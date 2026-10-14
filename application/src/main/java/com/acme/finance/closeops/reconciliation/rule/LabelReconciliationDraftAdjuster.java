package com.acme.finance.closeops.reconciliation.rule;

import java.util.Map;

public record LabelReconciliationDraftAdjuster(Map<String, Double> factors) implements ReconciliationDraftFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReconciliationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
