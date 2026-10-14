package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictForecastMetricAdjuster(double step) implements StrictForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictForecastMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
