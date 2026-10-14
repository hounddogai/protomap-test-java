package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedRatingBatchAdjuster(double step) implements WeightedRatingBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedRatingBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
