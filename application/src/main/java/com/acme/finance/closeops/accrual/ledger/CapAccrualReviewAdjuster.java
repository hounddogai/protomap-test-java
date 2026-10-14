package com.acme.finance.closeops.accrual.ledger;

public record CapAccrualReviewAdjuster(double cap) implements AccrualReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualReview item, double value) {
        return Math.min(value, cap);
    }
}
