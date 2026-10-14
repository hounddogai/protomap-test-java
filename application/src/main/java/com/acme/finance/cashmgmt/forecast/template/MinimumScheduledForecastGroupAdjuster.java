package com.acme.finance.cashmgmt.forecast.template;

public record MinimumScheduledForecastGroupAdjuster(double minimum) implements ScheduledForecastGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledForecastGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
