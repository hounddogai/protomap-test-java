package com.acme.finance.closeops.reconciliation.agreement;

import java.util.Map;

public record NameReconciliationTemplateAdjuster(
        Map<String, Double> factors) implements ReconciliationTemplateModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ReconciliationTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
