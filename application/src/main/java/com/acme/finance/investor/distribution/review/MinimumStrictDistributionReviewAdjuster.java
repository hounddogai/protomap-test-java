package com.acme.finance.investor.distribution.review;

public record MinimumStrictDistributionReviewAdjuster(double minimum) implements StrictDistributionReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictDistributionReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
