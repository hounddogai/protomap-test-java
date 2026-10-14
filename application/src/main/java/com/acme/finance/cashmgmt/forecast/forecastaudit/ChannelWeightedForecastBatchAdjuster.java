package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.Map;

public record ChannelWeightedForecastBatchAdjuster(Map<String, Double> factors) implements WeightedForecastBatchFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(WeightedForecastBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
