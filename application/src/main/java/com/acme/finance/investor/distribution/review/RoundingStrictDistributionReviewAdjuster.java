package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictDistributionReviewAdjuster(double step) implements StrictDistributionReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictDistributionReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
