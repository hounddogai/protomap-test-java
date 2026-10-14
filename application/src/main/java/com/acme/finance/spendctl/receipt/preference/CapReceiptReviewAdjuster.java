package com.acme.finance.spendctl.receipt.preference;

public record CapReceiptReviewAdjuster(double cap) implements ReceiptReviewModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptReview item, double value) {
        return Math.min(value, cap);
    }
}
