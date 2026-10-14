package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;

public record TieredScheduledForecastGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledForecastGroupStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledForecastGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
