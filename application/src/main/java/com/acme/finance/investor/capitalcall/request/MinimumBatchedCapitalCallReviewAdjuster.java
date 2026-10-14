package com.acme.finance.investor.capitalcall.request;

public record MinimumBatchedCapitalCallReviewAdjuster(double minimum) implements BatchedCapitalCallReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedCapitalCallReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
