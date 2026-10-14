package com.acme.finance.fpna.planversion.request;

public record PlanVersionReviewExpiresAtOffsetAdjuster(double weight) implements PlanVersionReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(PlanVersionReview item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
