package com.acme.finance.credit.limitbreach.review;

public record CapLimitBreachReviewAdjuster(double cap) implements LimitBreachReviewStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachReview item, double value) {
        return Math.min(value, cap);
    }
}
