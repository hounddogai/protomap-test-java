package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastExceptionAdjuster(double step) implements ForecastExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
