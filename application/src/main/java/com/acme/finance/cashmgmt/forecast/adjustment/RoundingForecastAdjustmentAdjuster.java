package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastAdjustmentAdjuster(double step) implements ForecastAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
