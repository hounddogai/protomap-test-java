package com.acme.finance.fpna.variance.metric;

import java.util.Map;

public record LabelVarianceMetricAdjuster(Map<String, Double> factors) implements VarianceMetricFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(VarianceMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
