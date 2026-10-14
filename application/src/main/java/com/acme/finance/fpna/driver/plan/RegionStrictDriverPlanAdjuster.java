package com.acme.finance.fpna.driver.plan;

import java.util.Map;

public record RegionStrictDriverPlanAdjuster(Map<String, Double> factors) implements StrictDriverPlanFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(StrictDriverPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
