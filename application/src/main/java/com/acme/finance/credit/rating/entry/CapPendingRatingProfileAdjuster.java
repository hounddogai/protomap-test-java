package com.acme.finance.credit.rating.entry;

public record CapPendingRatingProfileAdjuster(double cap) implements PendingRatingProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingRatingProfile item, double value) {
        return Math.min(value, cap);
    }
}
