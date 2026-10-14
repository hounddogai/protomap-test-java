package com.acme.finance.spendctl.receipt.review;

public record PrimaryReceiptReviewCreatedAtOffsetAdjuster(double weight) implements PrimaryReceiptReviewFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PrimaryReceiptReview item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
