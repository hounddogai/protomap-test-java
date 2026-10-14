package com.acme.finance.credit.exposure.allocation;

import java.util.Map;

public record SegmentAdaptiveExposureAllocationAdjuster(
        Map<String, Double> factors) implements AdaptiveExposureAllocationFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AdaptiveExposureAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
