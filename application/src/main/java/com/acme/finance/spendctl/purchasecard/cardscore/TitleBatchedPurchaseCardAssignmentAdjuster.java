package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.Map;

public record TitleBatchedPurchaseCardAssignmentAdjuster(
        Map<String, Double> factors) implements BatchedPurchaseCardAssignmentAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BatchedPurchaseCardAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
