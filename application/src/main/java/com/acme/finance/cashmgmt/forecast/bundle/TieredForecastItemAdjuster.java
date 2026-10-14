package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;

public record TieredForecastItemAdjuster(List<Double> bounds, List<Double> rates) implements ForecastItemModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ForecastItem item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
