package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.Map;

public record RegionManualForecastDraftAdjuster(Map<String, Double> factors) implements ManualForecastDraftFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ManualForecastDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
