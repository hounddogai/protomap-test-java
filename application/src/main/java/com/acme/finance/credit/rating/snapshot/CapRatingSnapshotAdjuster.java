package com.acme.finance.credit.rating.snapshot;

public record CapRatingSnapshotAdjuster(double cap) implements RatingSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
