package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalForecastGroupAdjuster(double step) implements RegionalForecastGroupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalForecastGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
