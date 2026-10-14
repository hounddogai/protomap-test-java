package com.acme.finance.cashmgmt.forecast.summary;

import java.util.Map;

public record LocaleForecastCheckpointAdjuster(Map<String, Double> factors) implements ForecastCheckpointFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ForecastCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
