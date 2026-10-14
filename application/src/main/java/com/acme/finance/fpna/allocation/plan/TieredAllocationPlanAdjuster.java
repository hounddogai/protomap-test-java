package com.acme.finance.fpna.allocation.plan;

import java.util.List;

public record TieredAllocationPlanAdjuster(List<Double> bounds, List<Double> rates) implements AllocationPlanModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationPlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
