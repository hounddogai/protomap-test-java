package com.acme.finance.taxops.taxreturn.review;

public record CapStrictTaxReturnReviewAdjuster(double cap) implements StrictTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictTaxReturnReview item, double value) {
        return Math.min(value, cap);
    }
}
