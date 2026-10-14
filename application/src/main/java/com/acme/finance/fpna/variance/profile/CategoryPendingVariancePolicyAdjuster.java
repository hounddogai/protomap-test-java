package com.acme.finance.fpna.variance.profile;

import java.util.Map;

public record CategoryPendingVariancePolicyAdjuster(
        Map<String, Double> factors) implements PendingVariancePolicyFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PendingVariancePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
