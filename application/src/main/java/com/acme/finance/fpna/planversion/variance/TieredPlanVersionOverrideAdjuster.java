package com.acme.finance.fpna.planversion.variance;

import java.util.List;

public record TieredPlanVersionOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PlanVersionOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PlanVersionOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
