package com.acme.finance.spendctl.purchasecard.bundle;

public record CapPurchaseCardCheckpointAdjuster(double cap) implements PurchaseCardCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
