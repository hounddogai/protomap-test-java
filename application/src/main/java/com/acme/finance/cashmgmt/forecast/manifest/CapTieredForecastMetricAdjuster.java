package com.acme.finance.cashmgmt.forecast.manifest;

public record CapTieredForecastMetricAdjuster(double cap) implements TieredForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredForecastMetric item, double value) {
        return Math.min(value, cap);
    }
}
