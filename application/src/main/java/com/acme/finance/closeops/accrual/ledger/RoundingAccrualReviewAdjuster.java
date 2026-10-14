package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualReviewAdjuster(double step) implements AccrualReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
