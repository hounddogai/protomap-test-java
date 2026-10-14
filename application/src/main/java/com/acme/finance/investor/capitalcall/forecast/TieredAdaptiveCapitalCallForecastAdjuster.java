package com.acme.finance.investor.capitalcall.forecast;

import java.util.List;

public record TieredAdaptiveCapitalCallForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveCapitalCallForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveCapitalCallForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
