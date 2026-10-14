package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingBaselineAdjuster(double step) implements RatingBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
