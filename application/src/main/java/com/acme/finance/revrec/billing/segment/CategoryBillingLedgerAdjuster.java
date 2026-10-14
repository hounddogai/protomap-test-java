package com.acme.finance.revrec.billing.segment;

import java.util.Map;

public record CategoryBillingLedgerAdjuster(Map<String, Double> factors) implements BillingLedgerStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(BillingLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
