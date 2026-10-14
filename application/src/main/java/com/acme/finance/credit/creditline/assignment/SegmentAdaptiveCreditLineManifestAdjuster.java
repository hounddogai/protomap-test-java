package com.acme.finance.credit.creditline.assignment;

import java.util.Map;

public record SegmentAdaptiveCreditLineManifestAdjuster(
        Map<String, Double> factors) implements AdaptiveCreditLineManifestStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AdaptiveCreditLineManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
