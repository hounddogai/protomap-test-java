package com.acme.finance.cashmgmt.forecast.audit;

public record CapAdaptiveForecastAdjustmentAdjuster(double cap) implements AdaptiveForecastAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveForecastAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
