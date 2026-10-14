package com.acme.finance.spendctl.purchasecard.review;

public record MinimumPurchaseCardReviewAdjuster(double minimum) implements PurchaseCardReviewFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
