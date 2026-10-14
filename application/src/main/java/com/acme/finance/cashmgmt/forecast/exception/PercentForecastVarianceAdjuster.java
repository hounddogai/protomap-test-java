package com.acme.finance.cashmgmt.forecast.exception;

public record PercentForecastVarianceAdjuster(double percent) implements ForecastVarianceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
