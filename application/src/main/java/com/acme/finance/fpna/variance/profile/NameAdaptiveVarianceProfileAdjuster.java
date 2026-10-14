package com.acme.finance.fpna.variance.profile;

import java.util.Map;

public record NameAdaptiveVarianceProfileAdjuster(Map<String, Double> factors) implements AdaptiveVarianceProfileStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AdaptiveVarianceProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
