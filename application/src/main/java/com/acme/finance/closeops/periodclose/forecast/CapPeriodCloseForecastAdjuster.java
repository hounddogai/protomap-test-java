package com.acme.finance.closeops.periodclose.forecast;

public record CapPeriodCloseForecastAdjuster(double cap) implements PeriodCloseForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseForecast item, double value) {
        return Math.min(value, cap);
    }
}
