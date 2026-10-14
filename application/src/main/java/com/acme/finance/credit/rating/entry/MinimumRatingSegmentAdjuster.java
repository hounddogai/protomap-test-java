package com.acme.finance.credit.rating.entry;

public record MinimumRatingSegmentAdjuster(double minimum) implements RatingSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
