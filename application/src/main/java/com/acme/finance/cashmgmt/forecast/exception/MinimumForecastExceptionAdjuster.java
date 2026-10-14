package com.acme.finance.cashmgmt.forecast.exception;

public record MinimumForecastExceptionAdjuster(double minimum) implements ForecastExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
