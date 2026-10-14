package com.acme.finance.investor.capitalcall.forecast;

public record CapAdaptiveCapitalCallForecastAdjuster(double cap) implements AdaptiveCapitalCallForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveCapitalCallForecast item, double value) {
        return Math.min(value, cap);
    }
}
