package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.Map;

public record LabelDefaultForecastTierAdjuster(Map<String, Double> factors) implements DefaultForecastTierAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DefaultForecastTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
