package com.acme.finance.closeops.accrual.ledger;

public record MinimumAccrualReviewAdjuster(double minimum) implements AccrualReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
