package com.acme.finance.cashmgmt.forecast.summary;

public record CapForecastCheckpointAdjuster(double cap) implements ForecastCheckpointFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
