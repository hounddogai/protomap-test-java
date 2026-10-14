package com.acme.finance.spendctl.policybreach.forecast;

public record PolicyBreachReviewRetriesOffsetAdjuster(double weight) implements PolicyBreachReviewStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachReview item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
