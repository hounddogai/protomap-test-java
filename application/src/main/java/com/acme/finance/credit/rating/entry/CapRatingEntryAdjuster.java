package com.acme.finance.credit.rating.entry;

public record CapRatingEntryAdjuster(double cap) implements RatingEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingEntry item, double value) {
        return Math.min(value, cap);
    }
}
