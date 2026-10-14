package com.acme.finance.investor.distribution.profile;

import java.util.List;

public record TieredScheduledDistributionForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledDistributionForecastFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledDistributionForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
