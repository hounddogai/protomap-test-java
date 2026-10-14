package com.acme.finance.fpna.planversion.baseline;

import java.util.Map;

public record RegionCappedPlanVersionVarianceAdjuster(
        Map<String, Double> factors) implements CappedPlanVersionVarianceModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CappedPlanVersionVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
