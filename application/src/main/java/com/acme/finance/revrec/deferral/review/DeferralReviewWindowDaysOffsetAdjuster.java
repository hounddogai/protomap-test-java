package com.acme.finance.revrec.deferral.review;

public record DeferralReviewWindowDaysOffsetAdjuster(double weight) implements DeferralReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(DeferralReview item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
