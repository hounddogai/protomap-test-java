package com.acme.finance.cashmgmt.forecast.template;

public record CapForecastOverrideAdjuster(double cap) implements ForecastOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastOverride item, double value) {
        return Math.min(value, cap);
    }
}
