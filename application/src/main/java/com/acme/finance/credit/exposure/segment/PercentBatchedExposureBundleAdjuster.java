package com.acme.finance.credit.exposure.segment;

public record PercentBatchedExposureBundleAdjuster(double percent) implements BatchedExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedExposureBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
