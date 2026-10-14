package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingTargetAdjuster(double step) implements RatingTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
