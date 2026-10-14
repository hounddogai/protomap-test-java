package com.acme.finance.spendctl.purchasecard.cardscore;

public record MinimumBatchedPurchaseCardAssignmentAdjuster(
        double minimum) implements BatchedPurchaseCardAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPurchaseCardAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
