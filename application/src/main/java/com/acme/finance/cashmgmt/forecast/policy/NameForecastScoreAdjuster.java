package com.acme.finance.cashmgmt.forecast.policy;

import java.util.Map;

public record NameForecastScoreAdjuster(Map<String, Double> factors) implements ForecastScoreFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ForecastScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
