package com.acme.finance.credit.rating.batch;

import java.util.Map;

public record NameRatingMetricAdjuster(Map<String, Double> factors) implements RatingMetricAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RatingMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
