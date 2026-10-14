package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.Map;

public record LabelForecastItemAdjuster(Map<String, Double> factors) implements ForecastItemModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ForecastItem item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
