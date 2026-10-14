package com.acme.finance.credit.exposure.threshold;

public record PercentExposureThresholdAdjuster(double percent) implements ExposureThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
