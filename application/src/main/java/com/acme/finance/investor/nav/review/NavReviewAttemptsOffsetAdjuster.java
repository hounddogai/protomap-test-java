package com.acme.finance.investor.nav.review;

public record NavReviewAttemptsOffsetAdjuster(double weight) implements NavReviewFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(NavReview item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
