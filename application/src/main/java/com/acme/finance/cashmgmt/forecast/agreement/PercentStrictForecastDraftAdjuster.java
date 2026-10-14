package com.acme.finance.cashmgmt.forecast.agreement;

public record PercentStrictForecastDraftAdjuster(double percent) implements StrictForecastDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictForecastDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
