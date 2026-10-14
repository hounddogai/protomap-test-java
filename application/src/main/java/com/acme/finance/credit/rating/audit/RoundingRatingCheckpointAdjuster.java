package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingCheckpointAdjuster(double step) implements RatingCheckpointModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
