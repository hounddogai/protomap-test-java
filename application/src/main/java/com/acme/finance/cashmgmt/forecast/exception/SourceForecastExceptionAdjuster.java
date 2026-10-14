package com.acme.finance.cashmgmt.forecast.exception;

import java.util.Map;

public record SourceForecastExceptionAdjuster(Map<String, Double> factors) implements ForecastExceptionAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ForecastException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
