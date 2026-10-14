package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record CapDefaultForecastTierAdjuster(double cap) implements DefaultForecastTierAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultForecastTier item, double value) {
        return Math.min(value, cap);
    }
}
