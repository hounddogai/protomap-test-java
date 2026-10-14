package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;

public record TieredForecastTierAdjuster(List<Double> bounds, List<Double> rates) implements ForecastTierModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ForecastTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
