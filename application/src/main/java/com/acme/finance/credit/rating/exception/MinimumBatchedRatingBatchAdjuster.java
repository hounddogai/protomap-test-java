package com.acme.finance.credit.rating.exception;

public record MinimumBatchedRatingBatchAdjuster(double minimum) implements BatchedRatingBatchStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedRatingBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
