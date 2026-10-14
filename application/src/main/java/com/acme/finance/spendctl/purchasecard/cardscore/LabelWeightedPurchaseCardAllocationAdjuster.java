package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.Map;

public record LabelWeightedPurchaseCardAllocationAdjuster(
        Map<String, Double> factors) implements WeightedPurchaseCardAllocationAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WeightedPurchaseCardAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
