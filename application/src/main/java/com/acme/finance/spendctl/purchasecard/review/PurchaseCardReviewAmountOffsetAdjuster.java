package com.acme.finance.spendctl.purchasecard.review;

public record PurchaseCardReviewAmountOffsetAdjuster(double weight) implements PurchaseCardReviewFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardReview item, double value) {
        return value + item.getAmount() * weight;
    }
}
