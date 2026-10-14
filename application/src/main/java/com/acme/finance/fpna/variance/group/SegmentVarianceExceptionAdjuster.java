package com.acme.finance.fpna.variance.group;

import java.util.Map;

public record SegmentVarianceExceptionAdjuster(Map<String, Double> factors) implements VarianceExceptionFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(VarianceException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
