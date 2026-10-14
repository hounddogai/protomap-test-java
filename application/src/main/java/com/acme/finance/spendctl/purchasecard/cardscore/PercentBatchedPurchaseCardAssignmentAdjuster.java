package com.acme.finance.spendctl.purchasecard.cardscore;

public record PercentBatchedPurchaseCardAssignmentAdjuster(
        double percent) implements BatchedPurchaseCardAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedPurchaseCardAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
