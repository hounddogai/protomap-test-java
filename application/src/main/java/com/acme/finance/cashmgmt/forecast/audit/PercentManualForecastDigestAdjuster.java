package com.acme.finance.cashmgmt.forecast.audit;

public record PercentManualForecastDigestAdjuster(double percent) implements ManualForecastDigestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualForecastDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
