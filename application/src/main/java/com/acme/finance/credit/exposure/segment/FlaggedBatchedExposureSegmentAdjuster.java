package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedExposureSegmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedExposureSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedExposureSegment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
