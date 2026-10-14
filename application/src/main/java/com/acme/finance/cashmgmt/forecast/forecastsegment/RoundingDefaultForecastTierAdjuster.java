package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultForecastTierAdjuster(double step) implements DefaultForecastTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultForecastTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
