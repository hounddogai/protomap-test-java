package com.acme.finance.credit.exposure.exposuresnapshot;

public record PercentPendingExposureTargetAdjuster(double percent) implements PendingExposureTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingExposureTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
