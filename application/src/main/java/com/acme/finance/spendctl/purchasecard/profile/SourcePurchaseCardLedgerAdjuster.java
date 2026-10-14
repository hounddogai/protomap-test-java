package com.acme.finance.spendctl.purchasecard.profile;

import java.util.Map;

public record SourcePurchaseCardLedgerAdjuster(Map<String, Double> factors) implements PurchaseCardLedgerAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PurchaseCardLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
