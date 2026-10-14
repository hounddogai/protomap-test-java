package com.acme.finance.spendctl.spendlimit.limitrule;

public record RollingSpendLimitReviewBatchSizeOffsetAdjuster(double weight) implements RollingSpendLimitReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(RollingSpendLimitReview item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
