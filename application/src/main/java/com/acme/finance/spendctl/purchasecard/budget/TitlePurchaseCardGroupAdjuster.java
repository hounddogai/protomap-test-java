package com.acme.finance.spendctl.purchasecard.budget;

import java.util.Map;

public record TitlePurchaseCardGroupAdjuster(Map<String, Double> factors) implements PurchaseCardGroupStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PurchaseCardGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
