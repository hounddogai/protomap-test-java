package com.acme.finance.credit.rating.snapshot;

public record PercentRatingSnapshotAdjuster(double percent) implements RatingSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
