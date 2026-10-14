package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedCapitalCallReviewAdjuster(double step) implements BatchedCapitalCallReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedCapitalCallReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
