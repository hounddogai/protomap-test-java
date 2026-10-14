package com.acme.finance.credit.rating.target;

public record CapRatingDraftAdjuster(double cap) implements RatingDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingDraft item, double value) {
        return Math.min(value, cap);
    }
}
