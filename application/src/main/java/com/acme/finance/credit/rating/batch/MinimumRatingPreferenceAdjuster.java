package com.acme.finance.credit.rating.batch;

public record MinimumRatingPreferenceAdjuster(double minimum) implements RatingPreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
