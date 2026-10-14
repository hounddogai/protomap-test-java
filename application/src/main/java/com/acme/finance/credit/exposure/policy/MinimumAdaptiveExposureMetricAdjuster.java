package com.acme.finance.credit.exposure.policy;

public record MinimumAdaptiveExposureMetricAdjuster(double minimum) implements AdaptiveExposureMetricAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveExposureMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
