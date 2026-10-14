package com.acme.finance.fpna.variance.recorditem;

import java.util.Map;

public record SegmentVariancePolicyAdjuster(Map<String, Double> factors) implements VariancePolicyAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(VariancePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
