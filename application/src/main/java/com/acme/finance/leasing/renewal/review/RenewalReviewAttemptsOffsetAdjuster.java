package com.acme.finance.leasing.renewal.review;

public record RenewalReviewAttemptsOffsetAdjuster(double weight) implements RenewalReviewModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(RenewalReview item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
