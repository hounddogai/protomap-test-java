package com.acme.finance.credit.exposure.segment;

public record CapBatchedExposureSegmentAdjuster(double cap) implements BatchedExposureSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedExposureSegment item, double value) {
        return Math.min(value, cap);
    }
}
