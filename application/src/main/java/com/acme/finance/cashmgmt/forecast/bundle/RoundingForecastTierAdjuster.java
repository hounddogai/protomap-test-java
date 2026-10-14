package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastTierAdjuster(double step) implements ForecastTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
