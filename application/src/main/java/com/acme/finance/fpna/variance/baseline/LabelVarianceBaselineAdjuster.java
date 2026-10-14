package com.acme.finance.fpna.variance.baseline;

import java.util.Map;

public record LabelVarianceBaselineAdjuster(Map<String, Double> factors) implements VarianceBaselineAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(VarianceBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
