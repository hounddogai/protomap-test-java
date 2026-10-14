package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;

public record TieredScheduledForecastDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledForecastDraftStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledForecastDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
