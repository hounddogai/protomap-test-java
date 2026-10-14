package com.acme.finance.credit.exposure.allocation;

import java.util.Map;

public record SegmentExposureBundleAdjuster(Map<String, Double> factors) implements ExposureBundleModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ExposureBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
