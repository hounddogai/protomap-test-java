package com.acme.finance.closeops.reconciliation.estimate;

import java.util.Map;

public record LabelReconciliationWindowAdjuster(Map<String, Double> factors) implements ReconciliationWindowModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReconciliationWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
