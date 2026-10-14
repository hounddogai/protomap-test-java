package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachReviewAdjuster(double step) implements LimitBreachReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
