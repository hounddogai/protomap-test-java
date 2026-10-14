package com.acme.finance.credit.rating.seasonalratingwindow;

public record CapWeightedRatingBatchAdjuster(double cap) implements WeightedRatingBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedRatingBatch item, double value) {
        return Math.min(value, cap);
    }
}
