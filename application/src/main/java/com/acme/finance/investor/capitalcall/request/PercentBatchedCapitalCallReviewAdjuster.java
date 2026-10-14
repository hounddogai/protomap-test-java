package com.acme.finance.investor.capitalcall.request;

public record PercentBatchedCapitalCallReviewAdjuster(double percent) implements BatchedCapitalCallReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCapitalCallReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
