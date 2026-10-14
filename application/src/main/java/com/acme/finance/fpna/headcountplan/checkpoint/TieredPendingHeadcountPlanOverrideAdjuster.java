package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

public record TieredPendingHeadcountPlanOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingHeadcountPlanOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingHeadcountPlanOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
