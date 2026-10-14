package com.acme.finance.cashmgmt.forecast.plan;

public record PercentForecastMetricAdjuster(double percent) implements ForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
