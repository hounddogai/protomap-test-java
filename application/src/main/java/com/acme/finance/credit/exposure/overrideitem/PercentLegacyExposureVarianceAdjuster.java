package com.acme.finance.credit.exposure.overrideitem;

public record PercentLegacyExposureVarianceAdjuster(double percent) implements LegacyExposureVarianceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyExposureVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
