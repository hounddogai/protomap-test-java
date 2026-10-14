package com.acme.finance.credit.rating.exception;

import java.util.Map;

public record ChannelBatchedRatingBatchAdjuster(Map<String, Double> factors) implements BatchedRatingBatchStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(BatchedRatingBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
