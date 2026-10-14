package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

public record TieredRollingHeadcountPlanOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingHeadcountPlanOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingHeadcountPlanOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
