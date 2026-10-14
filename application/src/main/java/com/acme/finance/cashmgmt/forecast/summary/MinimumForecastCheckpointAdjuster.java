package com.acme.finance.cashmgmt.forecast.summary;

public record MinimumForecastCheckpointAdjuster(double minimum) implements ForecastCheckpointFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
