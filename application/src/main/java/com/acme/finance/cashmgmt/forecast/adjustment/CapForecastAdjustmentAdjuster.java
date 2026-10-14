package com.acme.finance.cashmgmt.forecast.adjustment;

public record CapForecastAdjustmentAdjuster(double cap) implements ForecastAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
