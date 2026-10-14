package com.acme.finance.cashmgmt.forecast.summary;

import java.util.Map;

public record TitleForecastSummaryAdjuster(Map<String, Double> factors) implements ForecastSummaryStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ForecastSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
