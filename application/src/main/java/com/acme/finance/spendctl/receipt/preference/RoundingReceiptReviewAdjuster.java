package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptReviewAdjuster(double step) implements ReceiptReviewModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
