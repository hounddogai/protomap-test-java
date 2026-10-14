package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastOverrideAdjuster(double step) implements ForecastOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
