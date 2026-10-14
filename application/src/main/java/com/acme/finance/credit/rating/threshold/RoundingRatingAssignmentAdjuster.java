package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingAssignmentAdjuster(double step) implements RatingAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
