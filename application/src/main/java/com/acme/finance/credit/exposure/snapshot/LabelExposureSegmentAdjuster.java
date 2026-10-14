package com.acme.finance.credit.exposure.snapshot;

import java.util.Map;

public record LabelExposureSegmentAdjuster(Map<String, Double> factors) implements ExposureSegmentStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ExposureSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
