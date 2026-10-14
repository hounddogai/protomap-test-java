package com.acme.finance.spendctl.purchasecard.claim;

public record MinimumManualPurchaseCardCheckpointAdjuster(
        double minimum) implements ManualPurchaseCardCheckpointFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPurchaseCardCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
