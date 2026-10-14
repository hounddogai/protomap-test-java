package com.acme.finance.revrec.billing.score;

public record BillingReviewAmountOffsetAdjuster(double weight) implements BillingReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(BillingReview item, double value) {
        return value + item.getAmount() * weight;
    }
}
