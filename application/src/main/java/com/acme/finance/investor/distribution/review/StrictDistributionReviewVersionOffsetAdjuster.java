package com.acme.finance.investor.distribution.review;

public record StrictDistributionReviewVersionOffsetAdjuster(double weight) implements StrictDistributionReviewStep {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(StrictDistributionReview item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
