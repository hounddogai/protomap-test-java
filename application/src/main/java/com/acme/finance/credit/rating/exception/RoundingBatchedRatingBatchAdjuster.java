package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedRatingBatchAdjuster(double step) implements BatchedRatingBatchStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedRatingBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
