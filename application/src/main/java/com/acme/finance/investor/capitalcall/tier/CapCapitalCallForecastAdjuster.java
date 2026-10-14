package com.acme.finance.investor.capitalcall.tier;

public record CapCapitalCallForecastAdjuster(double cap) implements CapitalCallForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallForecast item, double value) {
        return Math.min(value, cap);
    }
}
