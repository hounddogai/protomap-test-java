package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredForecastMetricAdjuster(double step) implements TieredForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredForecastMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
