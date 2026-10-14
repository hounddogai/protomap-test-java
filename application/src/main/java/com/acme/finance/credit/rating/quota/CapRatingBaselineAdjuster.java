package com.acme.finance.credit.rating.quota;

public record CapRatingBaselineAdjuster(double cap) implements RatingBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingBaseline item, double value) {
        return Math.min(value, cap);
    }
}
