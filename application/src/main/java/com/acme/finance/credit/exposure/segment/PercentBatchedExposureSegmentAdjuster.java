package com.acme.finance.credit.exposure.segment;

public record PercentBatchedExposureSegmentAdjuster(double percent) implements BatchedExposureSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedExposureSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
