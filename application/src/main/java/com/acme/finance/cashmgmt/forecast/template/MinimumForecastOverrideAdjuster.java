package com.acme.finance.cashmgmt.forecast.template;

public record MinimumForecastOverrideAdjuster(double minimum) implements ForecastOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
