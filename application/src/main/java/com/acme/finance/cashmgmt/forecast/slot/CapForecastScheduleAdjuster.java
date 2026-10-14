package com.acme.finance.cashmgmt.forecast.slot;

public record CapForecastScheduleAdjuster(double cap) implements ForecastScheduleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastSchedule item, double value) {
        return Math.min(value, cap);
    }
}
