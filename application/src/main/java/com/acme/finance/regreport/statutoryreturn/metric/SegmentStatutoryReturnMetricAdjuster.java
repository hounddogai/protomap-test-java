package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.Map;

public record SegmentStatutoryReturnMetricAdjuster(Map<String, Double> factors) implements StatutoryReturnMetricFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(StatutoryReturnMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
