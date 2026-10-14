package com.acme.finance.closeops.reconciliation.rule;

import java.util.Map;

public record SegmentReconciliationRuleAdjuster(Map<String, Double> factors) implements ReconciliationRuleFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ReconciliationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
