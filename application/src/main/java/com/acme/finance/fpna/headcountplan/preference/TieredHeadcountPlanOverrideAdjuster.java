package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;

public record TieredHeadcountPlanOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements HeadcountPlanOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(HeadcountPlanOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
