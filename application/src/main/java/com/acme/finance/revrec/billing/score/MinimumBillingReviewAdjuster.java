package com.acme.finance.revrec.billing.score;

public record MinimumBillingReviewAdjuster(double minimum) implements BillingReviewAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
