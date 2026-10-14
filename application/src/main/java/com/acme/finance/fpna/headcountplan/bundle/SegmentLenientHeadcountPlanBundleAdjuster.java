package com.acme.finance.fpna.headcountplan.bundle;

import java.util.Map;

public record SegmentLenientHeadcountPlanBundleAdjuster(
        Map<String, Double> factors) implements LenientHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(LenientHeadcountPlanBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
