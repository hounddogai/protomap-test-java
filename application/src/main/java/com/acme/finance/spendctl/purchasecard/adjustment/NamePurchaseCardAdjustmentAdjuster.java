package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.Map;

public record NamePurchaseCardAdjustmentAdjuster(
        Map<String, Double> factors) implements PurchaseCardAdjustmentModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PurchaseCardAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
