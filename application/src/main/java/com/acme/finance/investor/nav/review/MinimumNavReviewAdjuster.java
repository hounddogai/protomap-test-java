package com.acme.finance.investor.nav.review;

public record MinimumNavReviewAdjuster(double minimum) implements NavReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
