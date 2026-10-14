package com.acme.finance.revrec.billing.score;

public record PercentBillingReviewAdjuster(double percent) implements BillingReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
