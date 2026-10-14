package com.acme.finance.fpna.variance.bundle;

import java.util.Map;

public record TitleVarianceCycleAdjuster(Map<String, Double> factors) implements VarianceCycleAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(VarianceCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
