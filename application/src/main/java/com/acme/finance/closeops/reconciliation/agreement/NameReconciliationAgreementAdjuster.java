package com.acme.finance.closeops.reconciliation.agreement;

import java.util.Map;

public record NameReconciliationAgreementAdjuster(
        Map<String, Double> factors) implements ReconciliationAgreementAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ReconciliationAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
