package com.acme.finance.cashmgmt.forecast.plan;

public record MinimumForecastMetricAdjuster(double minimum) implements ForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
