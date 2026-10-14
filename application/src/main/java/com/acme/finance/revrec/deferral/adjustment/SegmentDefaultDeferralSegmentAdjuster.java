package com.acme.finance.revrec.deferral.adjustment;

import java.util.Map;

public record SegmentDefaultDeferralSegmentAdjuster(
        Map<String, Double> factors) implements DefaultDeferralSegmentFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(DefaultDeferralSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
