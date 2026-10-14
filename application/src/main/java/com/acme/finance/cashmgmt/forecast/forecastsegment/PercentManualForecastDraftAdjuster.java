package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record PercentManualForecastDraftAdjuster(double percent) implements ManualForecastDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualForecastDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
