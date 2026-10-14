package com.acme.finance.fpna.planversion.policy;

import java.util.List;

public record TieredTieredPlanVersionOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredPlanVersionOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredPlanVersionOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
