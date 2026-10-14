package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.Map;

public record NameAdaptivePurchaseCardExceptionAdjuster(
        Map<String, Double> factors) implements AdaptivePurchaseCardExceptionAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AdaptivePurchaseCardException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
