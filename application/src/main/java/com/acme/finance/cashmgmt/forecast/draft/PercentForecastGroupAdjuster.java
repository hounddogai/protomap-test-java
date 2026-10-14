package com.acme.finance.cashmgmt.forecast.draft;

public record PercentForecastGroupAdjuster(double percent) implements ForecastGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
