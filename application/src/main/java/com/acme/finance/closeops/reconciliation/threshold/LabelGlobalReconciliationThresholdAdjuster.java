package com.acme.finance.closeops.reconciliation.threshold;

import java.util.Map;

public record LabelGlobalReconciliationThresholdAdjuster(
        Map<String, Double> factors) implements GlobalReconciliationThresholdModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(GlobalReconciliationThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
