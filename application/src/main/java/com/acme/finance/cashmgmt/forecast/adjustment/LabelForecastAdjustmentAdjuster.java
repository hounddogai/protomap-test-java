package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.Map;

public record LabelForecastAdjustmentAdjuster(Map<String, Double> factors) implements ForecastAdjustmentFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ForecastAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
