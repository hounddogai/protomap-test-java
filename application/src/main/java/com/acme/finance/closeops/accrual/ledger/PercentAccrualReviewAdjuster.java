package com.acme.finance.closeops.accrual.ledger;

public record PercentAccrualReviewAdjuster(double percent) implements AccrualReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
