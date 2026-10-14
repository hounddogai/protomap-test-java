package com.acme.finance.credit.exposure.defaultexposurebundle;

public record PercentLegacyExposureBundleAdjuster(double percent) implements LegacyExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyExposureBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
