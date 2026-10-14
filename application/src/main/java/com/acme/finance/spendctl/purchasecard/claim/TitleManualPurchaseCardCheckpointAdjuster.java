package com.acme.finance.spendctl.purchasecard.claim;

import java.util.Map;

public record TitleManualPurchaseCardCheckpointAdjuster(
        Map<String, Double> factors) implements ManualPurchaseCardCheckpointFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ManualPurchaseCardCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
