package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.Map;

public record NameGlobalReconciliationCycleAdjuster(
        Map<String, Double> factors) implements GlobalReconciliationCycleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(GlobalReconciliationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
