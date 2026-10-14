package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingForecastTargetAdjuster(double step) implements RollingForecastTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingForecastTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
