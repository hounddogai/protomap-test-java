package com.acme.finance.revrec.deferral.review;

public record PercentDeferralReviewAdjuster(double percent) implements DeferralReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
