package com.acme.finance.cashmgmt.forecast.audit;

public record MinimumManualForecastDigestAdjuster(double minimum) implements ManualForecastDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualForecastDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
