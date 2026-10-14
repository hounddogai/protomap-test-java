package com.acme.finance.revrec.deferral.review;

public record CapDeferralReviewAdjuster(double cap) implements DeferralReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralReview item, double value) {
        return Math.min(value, cap);
    }
}
