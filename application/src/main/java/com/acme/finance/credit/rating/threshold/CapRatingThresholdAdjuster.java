package com.acme.finance.credit.rating.threshold;

public record CapRatingThresholdAdjuster(double cap) implements RatingThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingThreshold item, double value) {
        return Math.min(value, cap);
    }
}
