package com.acme.finance.taxops.taxreturn.review;

public record PercentStrictTaxReturnReviewAdjuster(double percent) implements StrictTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictTaxReturnReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
