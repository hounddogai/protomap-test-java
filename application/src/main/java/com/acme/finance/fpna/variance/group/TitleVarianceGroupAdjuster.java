package com.acme.finance.fpna.variance.group;

import java.util.Map;

public record TitleVarianceGroupAdjuster(Map<String, Double> factors) implements VarianceGroupAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(VarianceGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
