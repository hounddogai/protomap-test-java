package com.acme.finance.cashmgmt.sweep.review;

public record SweepReviewFloorValueOffsetAdjuster(double weight) implements SweepReviewFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(SweepReview item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
