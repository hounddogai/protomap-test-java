package com.acme.finance.cashmgmt.forecast.summary;

public record PercentForecastCheckpointAdjuster(double percent) implements ForecastCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
