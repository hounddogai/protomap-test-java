package com.acme.finance.cashmgmt.forecast.draft;

public record CapForecastGroupAdjuster(double cap) implements ForecastGroupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastGroup item, double value) {
        return Math.min(value, cap);
    }
}
