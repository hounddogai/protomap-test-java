package com.acme.finance.fpna.headcountplan.metric;

import java.util.List;

public record TieredLegacyHeadcountPlanTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyHeadcountPlanTierFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyHeadcountPlanTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
