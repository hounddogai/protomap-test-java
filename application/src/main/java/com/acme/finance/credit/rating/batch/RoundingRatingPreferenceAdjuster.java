package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingPreferenceAdjuster(double step) implements RatingPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
