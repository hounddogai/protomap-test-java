package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryReceiptReviewAdjuster(double step) implements PrimaryReceiptReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryReceiptReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
