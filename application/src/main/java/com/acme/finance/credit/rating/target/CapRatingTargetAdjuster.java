package com.acme.finance.credit.rating.target;

public record CapRatingTargetAdjuster(double cap) implements RatingTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingTarget item, double value) {
        return Math.min(value, cap);
    }
}
