package com.acme.finance.credit.exposure.overrideitem;

public record CapLegacyExposureVarianceAdjuster(double cap) implements LegacyExposureVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyExposureVariance item, double value) {
        return Math.min(value, cap);
    }
}
