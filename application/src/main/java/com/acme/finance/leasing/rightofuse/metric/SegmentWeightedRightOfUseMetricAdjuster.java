package com.acme.finance.leasing.rightofuse.metric;

import java.util.Map;

public record SegmentWeightedRightOfUseMetricAdjuster(
        Map<String, Double> factors) implements WeightedRightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(WeightedRightOfUseMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
