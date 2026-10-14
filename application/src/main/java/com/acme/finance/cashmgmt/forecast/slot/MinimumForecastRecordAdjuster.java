package com.acme.finance.cashmgmt.forecast.slot;

public record MinimumForecastRecordAdjuster(double minimum) implements ForecastRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
