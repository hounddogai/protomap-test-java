package com.acme.finance.credit.rating.entry;

public record PercentRatingSegmentAdjuster(double percent) implements RatingSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
