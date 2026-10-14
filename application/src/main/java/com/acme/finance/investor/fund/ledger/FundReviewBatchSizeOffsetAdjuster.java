package com.acme.finance.investor.fund.ledger;

public record FundReviewBatchSizeOffsetAdjuster(double weight) implements FundReviewModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(FundReview item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
