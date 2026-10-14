package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastMetricAdjuster(double step) implements ForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
