package com.acme.finance.credit.creditline.milestone;

public record CreditLineReviewLimitOffsetAdjuster(double weight) implements CreditLineReviewModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(CreditLineReview item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
