package com.acme.finance.credit.rating.batch;

import java.util.List;

public record TieredRatingMetricAdjuster(List<Double> bounds, List<Double> rates) implements RatingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RatingMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
