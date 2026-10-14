package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.Map;

public record TitleForecastTierAdjuster(Map<String, Double> factors) implements ForecastTierModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ForecastTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
