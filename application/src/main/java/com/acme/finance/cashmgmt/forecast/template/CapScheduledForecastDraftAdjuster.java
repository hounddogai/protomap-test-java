package com.acme.finance.cashmgmt.forecast.template;

public record CapScheduledForecastDraftAdjuster(double cap) implements ScheduledForecastDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledForecastDraft item, double value) {
        return Math.min(value, cap);
    }
}
