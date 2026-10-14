package com.acme.finance.leasing.renewal.review;

public record PercentRenewalReviewAdjuster(double percent) implements RenewalReviewModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
