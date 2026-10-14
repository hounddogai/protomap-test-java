package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.Map;

public record TitlePurchaseCardCheckpointAdjuster(Map<String, Double> factors) implements PurchaseCardCheckpointStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PurchaseCardCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
