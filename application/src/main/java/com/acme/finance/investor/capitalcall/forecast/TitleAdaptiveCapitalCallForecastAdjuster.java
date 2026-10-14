package com.acme.finance.investor.capitalcall.forecast;

import java.util.Map;

public record TitleAdaptiveCapitalCallForecastAdjuster(
        Map<String, Double> factors) implements AdaptiveCapitalCallForecastAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AdaptiveCapitalCallForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
