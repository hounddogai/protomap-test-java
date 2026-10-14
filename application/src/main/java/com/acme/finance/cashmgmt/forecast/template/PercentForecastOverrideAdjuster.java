package com.acme.finance.cashmgmt.forecast.template;

public record PercentForecastOverrideAdjuster(double percent) implements ForecastOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
