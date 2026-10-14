package com.acme.finance.taxops.taxreturn.review;

public record MinimumStrictTaxReturnReviewAdjuster(double minimum) implements StrictTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictTaxReturnReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
