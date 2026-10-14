package com.acme.finance.taxops.taxreturn.review;

public record StrictTaxReturnReviewScoreOffsetAdjuster(double weight) implements StrictTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(StrictTaxReturnReview item, double value) {
        return value + item.getScore() * weight;
    }
}
