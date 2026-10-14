package com.acme.finance.credit.rating.snapshot;

public record RatingSnapshotThresholdOffsetAdjuster(double weight) implements RatingSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(RatingSnapshot item, double value) {
        return value + item.getThreshold() * weight;
    }
}
