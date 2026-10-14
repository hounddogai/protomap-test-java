package com.acme.finance.credit.limitbreach.review;

public record MinimumLimitBreachReviewAdjuster(double minimum) implements LimitBreachReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
