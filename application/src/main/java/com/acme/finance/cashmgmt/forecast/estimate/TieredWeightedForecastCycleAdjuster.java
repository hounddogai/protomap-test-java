package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;

public record TieredWeightedForecastCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedForecastCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedForecastCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
