package com.acme.finance.credit.rating.exception;

import java.util.List;

public record TieredBatchedRatingBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedRatingBatchStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedRatingBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
