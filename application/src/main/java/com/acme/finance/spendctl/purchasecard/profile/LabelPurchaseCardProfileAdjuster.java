package com.acme.finance.spendctl.purchasecard.profile;

import java.util.Map;

public record LabelPurchaseCardProfileAdjuster(Map<String, Double> factors) implements PurchaseCardProfileStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PurchaseCardProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
