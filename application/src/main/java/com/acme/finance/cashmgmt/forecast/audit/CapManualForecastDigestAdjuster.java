package com.acme.finance.cashmgmt.forecast.audit;

public record CapManualForecastDigestAdjuster(double cap) implements ManualForecastDigestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualForecastDigest item, double value) {
        return Math.min(value, cap);
    }
}
