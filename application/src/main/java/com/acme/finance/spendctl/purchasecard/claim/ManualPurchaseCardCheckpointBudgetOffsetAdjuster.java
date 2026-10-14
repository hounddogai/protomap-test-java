package com.acme.finance.spendctl.purchasecard.claim;

public record ManualPurchaseCardCheckpointBudgetOffsetAdjuster(
        double weight) implements ManualPurchaseCardCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ManualPurchaseCardCheckpoint item, double value) {
        return value + item.getBudget() * weight;
    }
}
