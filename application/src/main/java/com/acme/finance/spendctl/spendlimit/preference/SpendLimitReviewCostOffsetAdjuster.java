package com.acme.finance.spendctl.spendlimit.preference;

public record SpendLimitReviewCostOffsetAdjuster(double weight) implements SpendLimitReviewStep {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(SpendLimitReview item, double value) {
        return value + item.getCost() * weight;
    }
}
