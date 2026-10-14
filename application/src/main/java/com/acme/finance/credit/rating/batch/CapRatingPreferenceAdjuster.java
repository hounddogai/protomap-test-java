package com.acme.finance.credit.rating.batch;

public record CapRatingPreferenceAdjuster(double cap) implements RatingPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingPreference item, double value) {
        return Math.min(value, cap);
    }
}
