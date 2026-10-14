package com.acme.finance.fpna.variance.variancebundle;

import java.util.Map;

public record LocaleWeightedVarianceBundleAdjuster(
        Map<String, Double> factors) implements WeightedVarianceBundleModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(WeightedVarianceBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
