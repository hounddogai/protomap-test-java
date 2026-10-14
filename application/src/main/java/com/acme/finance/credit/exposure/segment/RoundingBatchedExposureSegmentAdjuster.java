package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedExposureSegmentAdjuster(double step) implements BatchedExposureSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedExposureSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
