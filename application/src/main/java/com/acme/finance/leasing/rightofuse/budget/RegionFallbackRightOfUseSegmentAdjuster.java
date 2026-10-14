package com.acme.finance.leasing.rightofuse.budget;

import java.util.Map;

public record RegionFallbackRightOfUseSegmentAdjuster(
        Map<String, Double> factors) implements FallbackRightOfUseSegmentFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(FallbackRightOfUseSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
