package com.acme.finance.credit.exposure.policy;

import java.util.Map;

public record SegmentManualExposurePolicyAdjuster(Map<String, Double> factors) implements ManualExposurePolicyAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ManualExposurePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
