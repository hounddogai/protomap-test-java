package com.acme.finance.credit.exposure.policy;

public record PercentAdaptiveExposureMetricAdjuster(double percent) implements AdaptiveExposureMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveExposureMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
