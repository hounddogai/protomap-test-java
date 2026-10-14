package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastItemAdjuster(double step) implements ForecastItemModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
