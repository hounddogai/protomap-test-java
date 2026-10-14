package com.acme.finance.cashmgmt.forecast.estimate;

public record CapRegionalForecastGroupAdjuster(double cap) implements RegionalForecastGroupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalForecastGroup item, double value) {
        return Math.min(value, cap);
    }
}
