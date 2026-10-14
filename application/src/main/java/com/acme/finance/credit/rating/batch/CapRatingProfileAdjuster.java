package com.acme.finance.credit.rating.batch;

public record CapRatingProfileAdjuster(double cap) implements RatingProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingProfile item, double value) {
        return Math.min(value, cap);
    }
}
