package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.Map;

public record LocaleCappedForecastBatchAdjuster(Map<String, Double> factors) implements CappedForecastBatchFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(CappedForecastBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
