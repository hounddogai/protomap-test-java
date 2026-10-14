package com.acme.finance.credit.exposure.segment;

import java.util.Map;

public record LabelBatchedExposureSegmentAdjuster(Map<String, Double> factors) implements BatchedExposureSegmentFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BatchedExposureSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
