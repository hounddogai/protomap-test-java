package com.acme.finance.fpna.planversion.item;

import java.util.List;

public record TieredPlanVersionItemAdjuster(List<Double> bounds, List<Double> rates) implements PlanVersionItemStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PlanVersionItem item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
