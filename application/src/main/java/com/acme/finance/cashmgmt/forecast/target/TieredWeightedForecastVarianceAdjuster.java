package com.acme.finance.cashmgmt.forecast.target;

import java.util.List;

public record TieredWeightedForecastVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedForecastVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedForecastVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
