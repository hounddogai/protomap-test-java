package com.acme.finance.cashmgmt.forecast.audit;

import java.util.Map;

public record TitleAdaptiveForecastAdjustmentAdjuster(
        Map<String, Double> factors) implements AdaptiveForecastAdjustmentFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AdaptiveForecastAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
