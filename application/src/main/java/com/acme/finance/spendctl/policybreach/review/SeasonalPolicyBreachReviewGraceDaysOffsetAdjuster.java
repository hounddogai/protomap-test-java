package com.acme.finance.spendctl.policybreach.review;

public record SeasonalPolicyBreachReviewGraceDaysOffsetAdjuster(
        double weight) implements SeasonalPolicyBreachReviewFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(SeasonalPolicyBreachReview item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
