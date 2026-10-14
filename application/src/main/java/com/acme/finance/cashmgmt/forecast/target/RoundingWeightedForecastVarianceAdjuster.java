package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedForecastVarianceAdjuster(double step) implements WeightedForecastVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedForecastVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
