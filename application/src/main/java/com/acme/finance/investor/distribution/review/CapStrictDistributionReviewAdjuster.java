package com.acme.finance.investor.distribution.review;

public record CapStrictDistributionReviewAdjuster(double cap) implements StrictDistributionReviewStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictDistributionReview item, double value) {
        return Math.min(value, cap);
    }
}
