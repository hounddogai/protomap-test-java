package com.acme.finance.spendctl.purchasecard.tier;

import java.util.Map;

public record NamePurchaseCardExceptionAdjuster(Map<String, Double> factors) implements PurchaseCardExceptionFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PurchaseCardException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
