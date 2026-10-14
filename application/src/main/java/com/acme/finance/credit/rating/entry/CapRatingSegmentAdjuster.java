package com.acme.finance.credit.rating.entry;

public record CapRatingSegmentAdjuster(double cap) implements RatingSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingSegment item, double value) {
        return Math.min(value, cap);
    }
}
