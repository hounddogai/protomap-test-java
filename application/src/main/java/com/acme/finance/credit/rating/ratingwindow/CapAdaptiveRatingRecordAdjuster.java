package com.acme.finance.credit.rating.ratingwindow;

public record CapAdaptiveRatingRecordAdjuster(double cap) implements AdaptiveRatingRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveRatingRecord item, double value) {
        return Math.min(value, cap);
    }
}
