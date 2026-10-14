package com.acme.finance.cashmgmt.forecast.exception;

import java.util.Map;

public record UnitForecastVarianceAdjuster(Map<String, Double> factors) implements ForecastVarianceStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ForecastVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
