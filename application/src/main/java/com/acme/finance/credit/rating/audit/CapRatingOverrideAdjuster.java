package com.acme.finance.credit.rating.audit;

public record CapRatingOverrideAdjuster(double cap) implements RatingOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingOverride item, double value) {
        return Math.min(value, cap);
    }
}
