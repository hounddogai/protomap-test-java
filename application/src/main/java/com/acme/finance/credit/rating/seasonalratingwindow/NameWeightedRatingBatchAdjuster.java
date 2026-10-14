package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.Map;

public record NameWeightedRatingBatchAdjuster(Map<String, Double> factors) implements WeightedRatingBatchFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WeightedRatingBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
