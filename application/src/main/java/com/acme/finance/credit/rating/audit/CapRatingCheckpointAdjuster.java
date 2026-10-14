package com.acme.finance.credit.rating.audit;

public record CapRatingCheckpointAdjuster(double cap) implements RatingCheckpointModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
