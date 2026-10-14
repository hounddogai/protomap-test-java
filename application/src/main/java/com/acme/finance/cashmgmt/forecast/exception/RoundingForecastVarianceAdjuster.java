package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastVarianceAdjuster(double step) implements ForecastVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
