package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPurchaseCardAssignmentAdjuster(
        double step) implements BatchedPurchaseCardAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPurchaseCardAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
