package com.acme.finance.credit.exposure.threshold;

public record CapExposureThresholdAdjuster(double cap) implements ExposureThresholdFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureThreshold item, double value) {
        return Math.min(value, cap);
    }
}
