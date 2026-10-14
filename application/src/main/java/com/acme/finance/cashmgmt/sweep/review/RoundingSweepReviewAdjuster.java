package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepReviewAdjuster(double step) implements SweepReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
