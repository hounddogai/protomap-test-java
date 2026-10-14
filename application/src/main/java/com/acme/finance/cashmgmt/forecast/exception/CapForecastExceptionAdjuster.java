package com.acme.finance.cashmgmt.forecast.exception;

public record CapForecastExceptionAdjuster(double cap) implements ForecastExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastException item, double value) {
        return Math.min(value, cap);
    }
}
