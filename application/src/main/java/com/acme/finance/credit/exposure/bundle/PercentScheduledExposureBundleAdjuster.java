package com.acme.finance.credit.exposure.bundle;

public record PercentScheduledExposureBundleAdjuster(double percent) implements ScheduledExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledExposureBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
