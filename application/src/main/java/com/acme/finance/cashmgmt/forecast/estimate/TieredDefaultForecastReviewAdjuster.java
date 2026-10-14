package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;

public record TieredDefaultForecastReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultForecastReviewModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultForecastReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
