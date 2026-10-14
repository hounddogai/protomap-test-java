package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingSnapshotAdjuster(double step) implements RatingSnapshotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
