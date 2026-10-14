package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.Map;

public record NameLenientReconciliationPreferenceAdjuster(
        Map<String, Double> factors) implements LenientReconciliationPreferenceAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LenientReconciliationPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
