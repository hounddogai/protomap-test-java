package com.acme.finance.cashmgmt.forecast.adjustment;

public record MinimumForecastAdjustmentAdjuster(double minimum) implements ForecastAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
