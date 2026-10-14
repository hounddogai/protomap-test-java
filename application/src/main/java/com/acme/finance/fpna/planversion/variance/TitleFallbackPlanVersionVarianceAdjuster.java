package com.acme.finance.fpna.planversion.variance;

import java.util.Map;

public record TitleFallbackPlanVersionVarianceAdjuster(
        Map<String, Double> factors) implements FallbackPlanVersionVarianceFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FallbackPlanVersionVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
