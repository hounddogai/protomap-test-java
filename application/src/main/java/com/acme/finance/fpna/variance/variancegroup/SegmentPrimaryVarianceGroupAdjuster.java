package com.acme.finance.fpna.variance.variancegroup;

import java.util.Map;

public record SegmentPrimaryVarianceGroupAdjuster(Map<String, Double> factors) implements PrimaryVarianceGroupAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(PrimaryVarianceGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
