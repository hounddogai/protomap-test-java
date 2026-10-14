package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;

public record TieredManualForecastDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualForecastDraftFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualForecastDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
