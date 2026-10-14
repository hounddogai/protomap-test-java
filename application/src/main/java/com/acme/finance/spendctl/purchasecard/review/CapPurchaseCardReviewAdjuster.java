package com.acme.finance.spendctl.purchasecard.review;

public record CapPurchaseCardReviewAdjuster(double cap) implements PurchaseCardReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardReview item, double value) {
        return Math.min(value, cap);
    }
}
