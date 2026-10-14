package com.acme.finance.cashmgmt.forecast.template;

public record CapScheduledForecastGroupAdjuster(double cap) implements ScheduledForecastGroupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledForecastGroup item, double value) {
        return Math.min(value, cap);
    }
}
