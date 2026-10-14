package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardCheckpointAdjuster(double step) implements PurchaseCardCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
