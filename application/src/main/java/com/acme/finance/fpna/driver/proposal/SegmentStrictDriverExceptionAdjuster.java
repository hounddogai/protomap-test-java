package com.acme.finance.fpna.driver.proposal;

import java.util.Map;

public record SegmentStrictDriverExceptionAdjuster(Map<String, Double> factors) implements StrictDriverExceptionFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(StrictDriverException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
