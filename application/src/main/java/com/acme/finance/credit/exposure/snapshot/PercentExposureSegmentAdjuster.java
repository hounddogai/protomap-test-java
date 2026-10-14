package com.acme.finance.credit.exposure.snapshot;

public record PercentExposureSegmentAdjuster(double percent) implements ExposureSegmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
