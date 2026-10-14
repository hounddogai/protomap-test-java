package com.acme.finance.spendctl.purchasecard.claim;

public record PercentManualPurchaseCardCheckpointAdjuster(
        double percent) implements ManualPurchaseCardCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualPurchaseCardCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
