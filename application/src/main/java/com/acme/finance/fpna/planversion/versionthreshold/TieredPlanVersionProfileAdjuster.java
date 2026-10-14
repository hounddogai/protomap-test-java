package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.List;

public record TieredPlanVersionProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PlanVersionProfileModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PlanVersionProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
