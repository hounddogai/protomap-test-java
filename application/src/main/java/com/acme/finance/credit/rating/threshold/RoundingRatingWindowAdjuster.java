package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingWindowAdjuster(double step) implements RatingWindowModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
