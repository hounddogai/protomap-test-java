package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationReviewAdjuster(double step) implements ReconciliationReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
