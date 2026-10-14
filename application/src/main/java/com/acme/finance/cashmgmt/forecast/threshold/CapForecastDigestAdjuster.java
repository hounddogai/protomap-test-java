package com.acme.finance.cashmgmt.forecast.threshold;

public record CapForecastDigestAdjuster(double cap) implements ForecastDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastDigest item, double value) {
        return Math.min(value, cap);
    }
}
