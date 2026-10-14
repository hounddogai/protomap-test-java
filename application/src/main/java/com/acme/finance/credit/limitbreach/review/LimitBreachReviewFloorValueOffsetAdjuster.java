package com.acme.finance.credit.limitbreach.review;

public record LimitBreachReviewFloorValueOffsetAdjuster(double weight) implements LimitBreachReviewStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(LimitBreachReview item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
