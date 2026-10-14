package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.Map;

public record CountryFallbackReconciliationDraftAdjuster(
        Map<String, Double> factors) implements FallbackReconciliationDraftStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FallbackReconciliationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
