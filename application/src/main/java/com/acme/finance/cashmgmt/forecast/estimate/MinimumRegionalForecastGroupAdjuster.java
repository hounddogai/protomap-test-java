package com.acme.finance.cashmgmt.forecast.estimate;

public record MinimumRegionalForecastGroupAdjuster(double minimum) implements RegionalForecastGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalForecastGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
