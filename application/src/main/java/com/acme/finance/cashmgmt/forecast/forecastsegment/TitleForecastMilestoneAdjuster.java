package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.Map;

public record TitleForecastMilestoneAdjuster(Map<String, Double> factors) implements ForecastMilestoneStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ForecastMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
