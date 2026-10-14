package com.acme.finance.investor.capitalcall.forecast;

public record PercentAdaptiveCapitalCallForecastAdjuster(
        double percent) implements AdaptiveCapitalCallForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveCapitalCallForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
