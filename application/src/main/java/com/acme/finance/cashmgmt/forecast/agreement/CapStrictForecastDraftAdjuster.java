package com.acme.finance.cashmgmt.forecast.agreement;

public record CapStrictForecastDraftAdjuster(double cap) implements StrictForecastDraftAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictForecastDraft item, double value) {
        return Math.min(value, cap);
    }
}
