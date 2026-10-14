package com.acme.finance.spendctl.receipt.preference;

public record MinimumReceiptReviewAdjuster(double minimum) implements ReceiptReviewModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
