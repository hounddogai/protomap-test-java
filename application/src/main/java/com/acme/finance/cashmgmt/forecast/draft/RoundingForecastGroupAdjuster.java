package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastGroupAdjuster(double step) implements ForecastGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
