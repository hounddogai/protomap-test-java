package com.acme.finance.fpna.planversion.variance;

import java.util.Map;

public record RegionPlanVersionMetricAdjuster(Map<String, Double> factors) implements PlanVersionMetricAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PlanVersionMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
