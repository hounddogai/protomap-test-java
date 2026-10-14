package com.acme.finance.cashmgmt.forecast.draft;

public record CapForecastDraftAdjuster(double cap) implements ForecastDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastDraft item, double value) {
        return Math.min(value, cap);
    }
}
