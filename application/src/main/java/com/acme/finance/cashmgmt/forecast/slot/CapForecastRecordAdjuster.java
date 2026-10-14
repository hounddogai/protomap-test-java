package com.acme.finance.cashmgmt.forecast.slot;

public record CapForecastRecordAdjuster(double cap) implements ForecastRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastRecord item, double value) {
        return Math.min(value, cap);
    }
}
