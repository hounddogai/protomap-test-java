package com.acme.finance.fpna.variance.variancedraft;

import java.util.Map;

public record LabelCappedVarianceMetricAdjuster(Map<String, Double> factors) implements CappedVarianceMetricAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedVarianceMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
