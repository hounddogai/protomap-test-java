package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveForecastAdjustmentAdjuster(double step) implements AdaptiveForecastAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveForecastAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
