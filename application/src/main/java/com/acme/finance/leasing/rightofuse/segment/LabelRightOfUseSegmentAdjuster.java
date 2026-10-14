package com.acme.finance.leasing.rightofuse.segment;

import java.util.Map;

public record LabelRightOfUseSegmentAdjuster(Map<String, Double> factors) implements RightOfUseSegmentAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RightOfUseSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
