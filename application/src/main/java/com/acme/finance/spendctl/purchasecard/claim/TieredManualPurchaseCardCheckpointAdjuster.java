package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;

public record TieredManualPurchaseCardCheckpointAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualPurchaseCardCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualPurchaseCardCheckpoint item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
